package com.tiendatech.tiendatech_api.repository;

import com.tiendatech.tiendatech_api.model.Envio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EnvioRepository extends JpaRepository<Envio, Long> {
    Optional<Envio> findByPedidoId(Long pedidoId);
    Optional<Envio> findByNumeroSeguimiento(String numeroSeguimiento);
    List<Envio> findByEstado(String estado);
}