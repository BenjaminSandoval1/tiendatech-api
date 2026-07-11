package com.tiendatech.tiendatech_api.controller;

import com.tiendatech.tiendatech_api.model.Resena;
import com.tiendatech.tiendatech_api.service.ResenaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/resenas")
@Tag(name = "Reseñas", description = "Gestión de reseñas y calificaciones de productos")
public class ResenaController {

    private final ResenaService resenaService;

    public ResenaController(ResenaService resenaService) {
        this.resenaService = resenaService;
    }

    @Operation(summary = "Listar reseñas")
    @ApiResponse(responseCode = "200", description = "Lista obtenida")
    @GetMapping
    public List<Resena> listar() { return resenaService.listar(); }

    @Operation(summary = "Obtener reseña por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reseña encontrada"),
            @ApiResponse(responseCode = "404", description = "Reseña no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Resena> obtener(@PathVariable Long id) {
        return resenaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Reseñas por producto")
    @ApiResponse(responseCode = "200", description = "Reseñas obtenidas")
    @GetMapping("/producto/{productoId}")
    public List<Resena> porProducto(@PathVariable Long productoId) {
        return resenaService.obtenerPorProducto(productoId);
    }

    @Operation(summary = "Reseñas por usuario")
    @ApiResponse(responseCode = "200", description = "Reseñas obtenidas")
    @GetMapping("/usuario/{usuarioId}")
    public List<Resena> porUsuario(@PathVariable Long usuarioId) {
        return resenaService.obtenerPorUsuario(usuarioId);
    }

    @Operation(summary = "Promedio de calificación del producto")
    @ApiResponse(responseCode = "200", description = "Promedio calculado")
    @GetMapping("/producto/{productoId}/promedio")
    public ResponseEntity<Map<String, Double>> promedio(@PathVariable Long productoId) {
        return ResponseEntity.ok(Map.of("promedio", resenaService.promedioCalificacion(productoId)));
    }

    @Operation(summary = "Crear reseña", description = "Registra una nueva reseña para un producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Reseña creada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<Resena> crear(@RequestBody Resena resena) {
        return new ResponseEntity<>(resenaService.crear(resena), HttpStatus.CREATED);
    }

    @Operation(summary = "Eliminar reseña")
    @ApiResponse(responseCode = "204", description = "Eliminada correctamente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        resenaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}