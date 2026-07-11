package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Pago;
import com.tiendatech.tiendatech_api.repository.PagoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PagoService {

    private static final Logger log = LoggerFactory.getLogger(PagoService.class);
    private final PagoRepository pagoRepository;

    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    public List<Pago> listar() {
        log.info("Listando todos los pagos");
        return pagoRepository.findAll();
    }

    public Optional<Pago> obtenerPorId(Long id) {
        log.info("Buscando pago con ID: {}", id);
        return pagoRepository.findById(id);
    }

    public List<Pago> obtenerPorPedido(Long pedidoId) {
        log.info("Buscando pagos del pedido ID: {}", pedidoId);
        return pagoRepository.findByPedidoId(pedidoId);
    }

    public Pago registrar(Pago pago) {
        log.info("Registrando pago para pedido ID: {}", pago.getPedidoId());
        Pago guardado = pagoRepository.save(pago);
        log.info("Pago registrado con ID: {}", guardado.getId());
        return guardado;
    }

    public Optional<Pago> aprobar(Long id) {
        log.info("Aprobando pago ID: {}", id);
        return pagoRepository.findById(id).map(p -> {
            p.setEstado("APROBADO");
            return pagoRepository.save(p);
        });
    }

    public Optional<Pago> rechazar(Long id) {
        log.warn("Rechazando pago ID: {}", id);
        return pagoRepository.findById(id).map(p -> {
            p.setEstado("RECHAZADO");
            return pagoRepository.save(p);
        });
    }
}