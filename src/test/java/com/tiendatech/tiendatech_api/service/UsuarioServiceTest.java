package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Role;
import com.tiendatech.tiendatech_api.model.Usuario;
import com.tiendatech.tiendatech_api.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario("Juan Perez", "juan@tiendatech.com", "123456");
        usuario.setId(1L);
    }

    @Test
    void registrar_DeberiaEncriptarPasswordYAsignarRolUser() {
        when(passwordEncoder.encode("123456")).thenReturn("passwordEncriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.registrar(usuario);

        assertNotNull(resultado);
        assertEquals(Role.ROLE_USER, usuario.getRole());
        verify(passwordEncoder, times(1)).encode("123456");
        verify(usuarioRepository, times(1)).save(usuario);
    }

    @Test
    void login_ConCredencialesCorrectas_DeberiaRetornarUsuario() {
        when(usuarioRepository.findByEmail("juan@tiendatech.com")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("123456", usuario.getPassword())).thenReturn(true);

        Optional<Usuario> resultado = usuarioService.login("juan@tiendatech.com", "123456");

        assertTrue(resultado.isPresent());
        assertEquals(usuario.getEmail(), resultado.get().getEmail());
    }

    @Test
    void login_ConPasswordIncorrecta_DeberiaRetornarVacio() {
        when(usuarioRepository.findByEmail("juan@tiendatech.com")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("passwordMala", usuario.getPassword())).thenReturn(false);

        Optional<Usuario> resultado = usuarioService.login("juan@tiendatech.com", "passwordMala");

        assertFalse(resultado.isPresent());
    }

    @Test
    void login_ConEmailInexistente_DeberiaRetornarVacio() {
        when(usuarioRepository.findByEmail("noexiste@tiendatech.com")).thenReturn(Optional.empty());

        Optional<Usuario> resultado = usuarioService.login("noexiste@tiendatech.com", "123456");

        assertFalse(resultado.isPresent());
        verify(passwordEncoder, never()).matches(any(), any());
    }

    @Test
    void listar_DeberiaRetornarTodosLosUsuarios() {
        when(usuarioRepository.findAll()).thenReturn(List.of(usuario));

        List<Usuario> resultado = usuarioService.listar();

        assertEquals(1, resultado.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_ConIdExistente_DeberiaRetornarUsuario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());
    }

    @Test
    void obtenerPorId_ConIdInexistente_DeberiaRetornarVacio() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Usuario> resultado = usuarioService.obtenerPorId(99L);

        assertFalse(resultado.isPresent());
    }

    @Test
    void eliminar_DeberiaLlamarAlRepositorio() {
        usuarioService.eliminar(1L);

        verify(usuarioRepository, times(1)).deleteById(1L);
    }
}