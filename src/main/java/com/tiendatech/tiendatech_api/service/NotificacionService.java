package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Notificacion;
import com.tiendatech.tiendatech_api.repository.NotificacionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificacionService {

    private static final Logger log = LoggerFactory.getLogger(NotificacionService.class);
    private final NotificacionRepository notificacionRepository;

    public NotificacionService(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    public List<Notificacion> listar() {
        log.info("Listando todas las notificaciones");
        return notificacionRepository.findAll();
    }

    public List<Notificacion> obtenerPorUsuario(Long usuarioId) {
        log.info("Obteniendo notificaciones del usuario ID: {}", usuarioId);
        return notificacionRepository.findByUsuarioId(usuarioId);
    }

    public List<Notificacion> obtenerNoLeidas(Long usuarioId) {
        log.info("Obteniendo notificaciones no leidas del usuario ID: {}", usuarioId);
        return notificacionRepository.findByUsuarioIdAndLeida(usuarioId, false);
    }

    public long contarNoLeidas(Long usuarioId) {
        return notificacionRepository.countByUsuarioIdAndLeida(usuarioId, false);
    }

    public Notificacion crear(Notificacion notificacion) {
        log.info("Creando notificacion tipo {} para usuario ID: {}",
                notificacion.getTipo(), notificacion.getUsuarioId());
        return notificacionRepository.save(notificacion);
    }

    public Optional<Notificacion> marcarLeida(Long id) {
        log.info("Marcando notificacion ID: {} como leida", id);
        return notificacionRepository.findById(id).map(n -> {
            n.setLeida(true);
            return notificacionRepository.save(n);
        });
    }

    public void marcarTodasLeidas(Long usuarioId) {
        log.info("Marcando todas las notificaciones del usuario ID: {} como leidas", usuarioId);
        List<Notificacion> noLeidas = notificacionRepository.findByUsuarioIdAndLeida(usuarioId, false);
        noLeidas.forEach(n -> n.setLeida(true));
        notificacionRepository.saveAll(noLeidas);
    }

    public void eliminar(Long id) {
        log.info("Eliminando notificacion ID: {}", id);
        notificacionRepository.deleteById(id);
    }
}