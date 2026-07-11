package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.ItemCarrito;
import com.tiendatech.tiendatech_api.repository.ItemCarritoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CarritoService {

    private static final Logger log = LoggerFactory.getLogger(CarritoService.class);
    private final ItemCarritoRepository itemCarritoRepository;

    public CarritoService(ItemCarritoRepository itemCarritoRepository) {
        this.itemCarritoRepository = itemCarritoRepository;
    }

    public List<ItemCarrito> obtenerCarrito(Long usuarioId) {
        log.info("Obteniendo carrito del usuario ID: {}", usuarioId);
        return itemCarritoRepository.findByUsuarioId(usuarioId);
    }

    public ItemCarrito agregarItem(ItemCarrito item) {
        log.info("Agregando item al carrito del usuario ID: {}", item.getUsuarioId());
        ItemCarrito guardado = itemCarritoRepository.save(item);
        log.info("Item agregado con ID: {}", guardado.getId());
        return guardado;
    }

    public Optional<ItemCarrito> actualizarCantidad(Long itemId, Integer cantidad) {
        log.info("Actualizando cantidad del item ID: {}", itemId);
        return itemCarritoRepository.findById(itemId).map(item -> {
            item.setCantidad(cantidad);
            return itemCarritoRepository.save(item);
        });
    }

    public void eliminarItem(Long itemId) {
        log.info("Eliminando item ID: {} del carrito", itemId);
        itemCarritoRepository.deleteById(itemId);
    }

    @Transactional
    public void vaciarCarrito(Long usuarioId) {
        log.info("Vaciando carrito del usuario ID: {}", usuarioId);
        itemCarritoRepository.deleteByUsuarioId(usuarioId);
    }

    public Double calcularTotal(Long usuarioId) {
        log.info("Calculando total del carrito del usuario ID: {}", usuarioId);
        return itemCarritoRepository.findByUsuarioId(usuarioId).stream()
                .mapToDouble(item -> item.getPrecioUnitario() * item.getCantidad())
                .sum();
    }
}