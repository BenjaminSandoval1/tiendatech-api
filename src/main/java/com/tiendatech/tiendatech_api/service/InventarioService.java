package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Inventario;
import com.tiendatech.tiendatech_api.repository.InventarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class InventarioService {

    private static final Logger log = LoggerFactory.getLogger(InventarioService.class);
    private final InventarioRepository inventarioRepository;

    public InventarioService(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    public List<Inventario> listar() {
        log.info("Listando todo el inventario");
        return inventarioRepository.findAll();
    }

    public Optional<Inventario> obtenerPorProducto(Long productoId) {
        log.info("Buscando inventario del producto ID: {}", productoId);
        return inventarioRepository.findByProductoId(productoId);
    }

    public Inventario guardar(Inventario inventario) {
        log.info("Guardando inventario para producto ID: {}", inventario.getProductoId());
        inventario.setUltimaActualizacion(LocalDateTime.now());
        return inventarioRepository.save(inventario);
    }

    public Optional<Inventario> actualizarStock(Long productoId, Integer nuevoStock) {
        log.info("Actualizando stock del producto ID: {} a {}", productoId, nuevoStock);
        return inventarioRepository.findByProductoId(productoId).map(inv -> {
            inv.setStockDisponible(nuevoStock);
            inv.setUltimaActualizacion(LocalDateTime.now());
            return inventarioRepository.save(inv);
        });
    }

    public List<Inventario> obtenerStockBajo() {
        log.warn("Consultando productos con stock bajo");
        return inventarioRepository.findByStockDisponibleLessThan(5);
    }

    public void eliminar(Long id) {
        log.info("Eliminando registro de inventario ID: {}", id);
        inventarioRepository.deleteById(id);
    }
}