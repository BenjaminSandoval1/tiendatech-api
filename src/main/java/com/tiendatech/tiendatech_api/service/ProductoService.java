package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Producto;
import com.tiendatech.tiendatech_api.repository.ProductoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private static final Logger log = LoggerFactory.getLogger(ProductoService.class);

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listar() {
        log.info("Listando todos los productos");
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        log.info("Buscando producto con ID: {}", id);
        return productoRepository.findById(id);
    }

    public Producto guardar(Producto producto) {
        log.info("Guardando producto: {}", producto.getNombre());
        Producto guardado = productoRepository.save(producto);
        log.info("Producto guardado con ID: {}", guardado.getId());
        return guardado;
    }

    public void eliminar(Long id) {
        log.info("Eliminando producto con ID: {}", id);
        productoRepository.deleteById(id);
    }
}