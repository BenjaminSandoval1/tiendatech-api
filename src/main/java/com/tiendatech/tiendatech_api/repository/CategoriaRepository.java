package com.tiendatech.tiendatech_api.repository;

import com.tiendatech.tiendatech_api.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}