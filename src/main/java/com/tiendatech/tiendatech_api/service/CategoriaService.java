package com.tiendatech.tiendatech_api.service;

import com.tiendatech.tiendatech_api.model.Categoria;
import com.tiendatech.tiendatech_api.repository.CategoriaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    private static final Logger log = LoggerFactory.getLogger(CategoriaService.class);

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listar() {
        log.info("Listando todas las categorias");
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> obtenerPorId(Long id) {
        log.info("Buscando categoria con ID: {}", id);
        return categoriaRepository.findById(id);
    }

    public Categoria guardar(Categoria categoria) {
        log.info("Guardando categoria: {}", categoria.getNombre());
        Categoria guardada = categoriaRepository.save(categoria);
        log.info("Categoria guardada con ID: {}", guardada.getId());
        return guardada;
    }

    public void eliminar(Long id) {
        log.info("Eliminando categoria con ID: {}", id);
        categoriaRepository.deleteById(id);
    }
}