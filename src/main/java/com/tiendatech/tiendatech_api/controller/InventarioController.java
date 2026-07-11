package com.tiendatech.tiendatech_api.controller;

import com.tiendatech.tiendatech_api.model.Inventario;
import com.tiendatech.tiendatech_api.service.InventarioService;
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
@RequestMapping("/api/v1/inventario")
@Tag(name = "Inventario", description = "Control de stock de productos")
public class InventarioController {

    private final InventarioService inventarioService;

    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @Operation(summary = "Listar inventario completo")
    @ApiResponse(responseCode = "200", description = "Inventario obtenido correctamente")
    @GetMapping
    public List<Inventario> listar() { return inventarioService.listar(); }

    @Operation(summary = "Obtener inventario por producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Inventario encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado en inventario")
    })
    @GetMapping("/producto/{productoId}")
    public ResponseEntity<Inventario> obtenerPorProducto(@PathVariable Long productoId) {
        return inventarioService.obtenerPorProducto(productoId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Registrar inventario", description = "Registra el stock inicial de un producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Inventario registrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<Inventario> guardar(@RequestBody Inventario inventario) {
        return new ResponseEntity<>(inventarioService.guardar(inventario), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar stock", description = "Modifica el stock disponible de un producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock actualizado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PatchMapping("/producto/{productoId}/stock")
    public ResponseEntity<Inventario> actualizarStock(@PathVariable Long productoId, @RequestBody Map<String, Integer> body) {
        return inventarioService.actualizarStock(productoId, body.get("stock"))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Productos con stock bajo", description = "Lista productos con stock menor a 5 unidades")
    @ApiResponse(responseCode = "200", description = "Lista obtenida")
    @GetMapping("/stock-bajo")
    public List<Inventario> stockBajo() { return inventarioService.obtenerStockBajo(); }

    @Operation(summary = "Eliminar registro de inventario")
    @ApiResponse(responseCode = "204", description = "Eliminado correctamente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        inventarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}