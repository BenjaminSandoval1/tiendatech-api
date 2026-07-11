package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Role;
import com.tiendatech.tiendatech_api.model.Usuario;
import com.tiendatech.tiendatech_api.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listar() {
        log.info("Listando todos los usuarios");
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtenerPorId(Long id) {
        log.info("Buscando usuario con ID: {}", id);
        return usuarioRepository.findById(id);
    }

    public Usuario registrar(Usuario usuario) {
        log.info("Registrando nuevo usuario: {}", usuario.getEmail());
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setRole(Role.ROLE_USER);
        Usuario guardado = usuarioRepository.save(usuario);
        log.info("Usuario registrado exitosamente con ID: {}", guardado.getId());
        return guardado;
    }

    public Optional<Usuario> login(String email, String password) {
        log.info("Intento de login para: {}", email);
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        if (usuario.isPresent() && passwordEncoder.matches(password, usuario.get().getPassword())) {
            log.info("Login exitoso para: {}", email);
            return usuario;
        }
        log.warn("Login fallido para: {}", email);
        return Optional.empty();
    }

    public void eliminar(Long id) {
        log.info("Eliminando usuario con ID: {}", id);
        usuarioRepository.deleteById(id);
    }
}