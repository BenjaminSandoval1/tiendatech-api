package com.tiendatech.tiendatech_api.repository;

import com.tiendatech.tiendatech_api.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {
    Optional<Inventario> findByProductoId(Long productoId);
    List<Inventario> findByStockDisponibleLessThan(Integer stock);
}