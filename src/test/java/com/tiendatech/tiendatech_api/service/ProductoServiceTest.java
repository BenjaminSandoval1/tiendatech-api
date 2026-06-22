package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Producto;
import com.tiendatech.tiendatech_api.repository.ProductoRepository;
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
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto producto;

    @BeforeEach
    void setUp() {
        producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Mouse Gamer");
        producto.setDescripcion("Mouse RGB 7200 DPI");
        producto.setPrecio(25990.0);
        producto.setStock(50);
    }

    @Test
    void listar_DeberiaRetornarTodosLosProductos() {
        when(productoRepository.findAll()).thenReturn(List.of(producto));

        List<Producto> resultado = productoService.listar();

        assertEquals(1, resultado.size());
        assertEquals("Mouse Gamer", resultado.get(0).getNombre());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_ConIdExistente_DeberiaRetornarProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        Optional<Producto> resultado = productoService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Mouse Gamer", resultado.get().getNombre());
    }

    @Test
    void obtenerPorId_ConIdInexistente_DeberiaRetornarVacio() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Producto> resultado = productoService.obtenerPorId(99L);

        assertFalse(resultado.isPresent());
    }

    @Test
    void guardar_DeberiaPersistirElProducto() {
        when(productoRepository.save(producto)).thenReturn(producto);

        Producto resultado = productoService.guardar(producto);

        assertNotNull(resultado);
        assertEquals(producto.getId(), resultado.getId());
        verify(productoRepository, times(1)).save(producto);
    }

    @Test
    void eliminar_DeberiaLlamarAlRepositorio() {
        productoService.eliminar(1L);

        verify(productoRepository, times(1)).deleteById(1L);
    }
}