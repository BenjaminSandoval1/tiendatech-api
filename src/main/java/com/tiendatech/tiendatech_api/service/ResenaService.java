package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Resena;
import com.tiendatech.tiendatech_api.repository.ResenaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResenaService {

    private static final Logger log = LoggerFactory.getLogger(ResenaService.class);
    private final ResenaRepository resenaRepository;

    public ResenaService(ResenaRepository resenaRepository) {
        this.resenaRepository = resenaRepository;
    }

    public List<Resena> listar() {
        log.info("Listando todas las resenas");
        return resenaRepository.findAll();
    }

    public Optional<Resena> obtenerPorId(Long id) {
        log.info("Buscando resena ID: {}", id);
        return resenaRepository.findById(id);
    }

    public List<Resena> obtenerPorProducto(Long productoId) {
        log.info("Buscando resenas del producto ID: {}", productoId);
        return resenaRepository.findByProductoId(productoId);
    }

    public List<Resena> obtenerPorUsuario(Long usuarioId) {
        log.info("Buscando resenas del usuario ID: {}", usuarioId);
        return resenaRepository.findByUsuarioId(usuarioId);
    }

    public Resena crear(Resena resena) {
        log.info("Creando resena para producto ID: {} por usuario ID: {}",
                resena.getProductoId(), resena.getUsuarioId());
        Resena guardada = resenaRepository.save(resena);
        log.info("Resena creada con ID: {}", guardada.getId());
        return guardada;
    }

    public Double promedioCalificacion(Long productoId) {
        log.info("Calculando promedio de calificacion del producto ID: {}", productoId);
        return resenaRepository.findByProductoId(productoId).stream()
                .mapToInt(Resena::getCalificacion)
                .average()
                .orElse(0.0);
    }

    public void eliminar(Long id) {
        log.info("Eliminando resena ID: {}", id);
        resenaRepository.deleteById(id);
    }
}