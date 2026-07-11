package com.tiendatech.tiendatech_api.repository;

import com.tiendatech.tiendatech_api.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PagoRepository extends JpaRepository<Pago, Long> {
    List<Pago> findByPedidoId(Long pedidoId);
    Optional<Pago> findByPedidoIdAndEstado(Long pedidoId, String estado);
}