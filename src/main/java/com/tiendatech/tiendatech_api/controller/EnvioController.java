package com.tiendatech.tiendatech_api.controller;

import com.tiendatech.tiendatech_api.model.Envio;
import com.tiendatech.tiendatech_api.service.EnvioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/envios")
@Tag(name = "Envíos", description = "Gestión y rastreo de envíos")
public class EnvioController {

    private final EnvioService envioService;

    public EnvioController(EnvioService envioService) {
        this.envioService = envioService;
    }

    @Operation(summary = "Listar envíos")
    @ApiResponse(responseCode = "200", description = "Lista obtenida")
    @GetMapping
    public List<Envio> listar() { return envioService.listar(); }

    @Operation(summary = "Obtener envío por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Envío encontrado"),
            @ApiResponse(responseCode = "404", description = "Envío no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Envio> obtener(@PathVariable Long id) {
        return envioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Rastrear envío", description = "Busca un envío por su número de seguimiento")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Envío encontrado"),
            @ApiResponse(responseCode = "404", description = "Número de seguimiento no encontrado")
    })
    @GetMapping("/rastrear/{numeroSeguimiento}")
    public ResponseEntity<Envio> rastrear(@PathVariable String numeroSeguimiento) {
        return envioService.rastrear(numeroSeguimiento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Registrar envío", description = "Registra un nuevo envío y genera número de seguimiento")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Envío registrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<Envio> registrar(@RequestBody Envio envio) {
        return new ResponseEntity<>(envioService.registrar(envio), HttpStatus.CREATED);
    }

    @Operation(summary = "Cambiar estado del envío")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado actualizado"),
            @ApiResponse(responseCode = "404", description = "Envío no encontrado")
    })
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Envio> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return envioService.cambiarEstado(id, body.get("estado"))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar envío")
    @ApiResponse(responseCode = "204", description = "Eliminado correctamente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        envioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}