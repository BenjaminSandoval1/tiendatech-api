package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Envio;
import com.tiendatech.tiendatech_api.repository.EnvioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EnvioService {

    private static final Logger log = LoggerFactory.getLogger(EnvioService.class);
    private final EnvioRepository envioRepository;

    public EnvioService(EnvioRepository envioRepository) {
        this.envioRepository = envioRepository;
    }

    public List<Envio> listar() {
        log.info("Listando todos los envios");
        return envioRepository.findAll();
    }

    public Optional<Envio> obtenerPorId(Long id) {
        log.info("Buscando envio ID: {}", id);
        return envioRepository.findById(id);
    }

    public Optional<Envio> rastrear(String numeroSeguimiento) {
        log.info("Rastreando envio con numero: {}", numeroSeguimiento);
        return envioRepository.findByNumeroSeguimiento(numeroSeguimiento);
    }

    public Envio registrar(Envio envio) {
        log.info("Registrando envio para pedido ID: {}", envio.getPedidoId());
        envio.setNumeroSeguimiento("TT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        Envio guardado = envioRepository.save(envio);
        log.info("Envio registrado con numero: {}", guardado.getNumeroSeguimiento());
        return guardado;
    }

    public Optional<Envio> cambiarEstado(Long id, String nuevoEstado) {
        log.info("Cambiando estado del envio ID: {} a {}", id, nuevoEstado);
        return envioRepository.findById(id).map(e -> {
            e.setEstado(nuevoEstado);
            return envioRepository.save(e);
        });
    }

    public void eliminar(Long id) {
        log.info("Eliminando envio ID: {}", id);
        envioRepository.deleteById(id);
    }
}