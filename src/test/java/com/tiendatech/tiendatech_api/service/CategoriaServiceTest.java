package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Categoria;
import com.tiendatech.tiendatech_api.repository.CategoriaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    private Categoria categoria;

    @BeforeEach
    void setUp() {
        categoria = new Categoria();
        categoria.setId(1L);
        categoria.setNombre("Periféricos");
        categoria.setDescripcion("Mouse, teclados, audífonos");
    }

    @Test
    void listar_DeberiaRetornarTodasLasCategorias() {
        when(categoriaRepository.findAll()).thenReturn(List.of(categoria));

        List<Categoria> resultado = categoriaService.listar();

        assertEquals(1, resultado.size());
        assertEquals("Periféricos", resultado.get(0).getNombre());
        verify(categoriaRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_ConIdExistente_DeberiaRetornarCategoria() {
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoria));

        Optional<Categoria> resultado = categoriaService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Periféricos", resultado.get().getNombre());
    }

    @Test
    void obtenerPorId_ConIdInexistente_DeberiaRetornarVacio() {
        when(categoriaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Categoria> resultado = categoriaService.obtenerPorId(99L);

        assertFalse(resultado.isPresent());
    }

    @Test
    void guardar_DeberiaPersistirLaCategoria() {
        when(categoriaRepository.save(categoria)).thenReturn(categoria);

        Categoria resultado = categoriaService.guardar(categoria);

        assertNotNull(resultado);
        assertEquals(categoria.getId(), resultado.getId());
        verify(categoriaRepository, times(1)).save(categoria);
    }

    @Test
    void eliminar_DeberiaLlamarAlRepositorio() {
        categoriaService.eliminar(1L);

        verify(categoriaRepository, times(1)).deleteById(1L);
    }
}