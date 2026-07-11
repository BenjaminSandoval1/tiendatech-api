package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Pedido;
import com.tiendatech.tiendatech_api.repository.PedidoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> listar() {
        log.info("Listando todos los pedidos");
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> obtenerPorId(Long id) {
        log.info("Buscando pedido con ID: {}", id);
        return pedidoRepository.findById(id);
    }

    public List<Pedido> obtenerPorUsuario(Long usuarioId) {
        log.info("Buscando pedidos del usuario ID: {}", usuarioId);
        return pedidoRepository.findByUsuarioId(usuarioId);
    }

    public Pedido crear(Pedido pedido) {
        log.info("Creando pedido para usuario ID: {}", pedido.getUsuarioId());
        Pedido guardado = pedidoRepository.save(pedido);
        log.info("Pedido creado con ID: {}", guardado.getId());
        return guardado;
    }

    public Optional<Pedido> cambiarEstado(Long id, String nuevoEstado) {
        log.info("Cambiando estado del pedido ID: {} a {}", id, nuevoEstado);
        return pedidoRepository.findById(id).map(p -> {
            p.setEstado(nuevoEstado);
            return pedidoRepository.save(p);
        });
    }

    public void eliminar(Long id) {
        log.info("Eliminando pedido con ID: {}", id);
        pedidoRepository.deleteById(id);
    }
}