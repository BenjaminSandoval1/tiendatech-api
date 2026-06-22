package com.tiendatech.tiendatech_api.controller;

import com.tiendatech.tiendatech_api.dto.AuthResponse;
import com.tiendatech.tiendatech_api.dto.LoginRequest;
import com.tiendatech.tiendatech_api.model.Usuario;
import com.tiendatech.tiendatech_api.security.JwtService;
import com.tiendatech.tiendatech_api.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v1/usuarios")
@Tag(name = "Usuarios", description = "Gestión de usuarios: registro, login, listado y carga masiva")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioService usuarioService, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.usuarioService = usuarioService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @Operation(summary = "Listar usuarios", description = "Obtiene todos los usuarios registrados en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de usuarios obtenida correctamente")
    })
    @GetMapping
    public CollectionModel<EntityModel<Usuario>> listar() {
        List<EntityModel<Usuario>> usuarios = usuarioService.listar().stream()
                .map(usuario -> EntityModel.of(usuario,
                        linkTo(methodOn(UsuarioController.class).obtenerUsuario(usuario.getId())).withSelfRel(),
                        linkTo(methodOn(UsuarioController.class).listar()).withRel("usuarios")
                ))
                .collect(Collectors.toList());

        return CollectionModel.of(usuarios,
                linkTo(methodOn(UsuarioController.class).listar()).withSelfRel());
    }

    @Operation(summary = "Obtener usuario por ID", description = "Busca un usuario específico mediante su identificador")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Usuario>> obtenerUsuario(@PathVariable Long id) {
        return usuarioService.obtenerPorId(id)
                .map(usuario -> EntityModel.of(usuario,
                        linkTo(methodOn(UsuarioController.class).obtenerUsuario(id)).withSelfRel(),
                        linkTo(methodOn(UsuarioController.class).listar()).withRel("usuarios")
                ))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Registrar usuario", description = "Crea un nuevo usuario con contraseña encriptada y rol USER por defecto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping("/registro")
    public ResponseEntity<EntityModel<Usuario>> registrar(@RequestBody Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        Usuario guardado = usuarioService.registrar(usuario);
        EntityModel<Usuario> model = EntityModel.of(guardado,
                linkTo(methodOn(UsuarioController.class).obtenerUsuario(guardado.getId())).withSelfRel(),
                linkTo(methodOn(UsuarioController.class).listar()).withRel("usuarios")
        );
        return new ResponseEntity<>(model, HttpStatus.CREATED);
    }

    @Operation(summary = "Carga masiva de usuarios", description = "Registra múltiples usuarios en una sola petición")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuarios cargados correctamente")
    })
    @PostMapping("/carga-masiva")
    public ResponseEntity<CollectionModel<EntityModel<Usuario>>> cargaMasiva(@RequestBody List<Usuario> usuarios) {
        List<EntityModel<Usuario>> guardados = new ArrayList<>();
        for (Usuario u : usuarios) {
            u.setPassword(passwordEncoder.encode(u.getPassword()));
            Usuario guardado = usuarioService.registrar(u);
            guardados.add(EntityModel.of(guardado,
                    linkTo(methodOn(UsuarioController.class).obtenerUsuario(guardado.getId())).withSelfRel(),
                    linkTo(methodOn(UsuarioController.class).listar()).withRel("usuarios")
            ));
        }
        return ResponseEntity.ok(CollectionModel.of(guardados,
                linkTo(methodOn(UsuarioController.class).listar()).withSelfRel()));
    }

    @Operation(summary = "Iniciar sesión", description = "Autentica al usuario y devuelve un token JWT")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login exitoso, token generado"),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas")
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<Usuario> usuario = usuarioService.login(request.getEmail(), request.getPassword());
        if (usuario.isPresent()) {
            String token = jwtService.generateToken(usuario.get().getEmail());
            return ResponseEntity.ok(new AuthResponse(token));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Credenciales inválidas"));
    }
}