package com.tiendatech.tiendatech_api.controller;

import com.tiendatech.tiendatech_api.model.ItemCarrito;
import com.tiendatech.tiendatech_api.service.CarritoService;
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
@RequestMapping("/api/v1/carrito")
@Tag(name = "Carrito", description = "Gestión del carrito de compras")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @Operation(summary = "Ver carrito", description = "Obtiene todos los items del carrito de un usuario")
    @ApiResponse(responseCode = "200", description = "Carrito obtenido correctamente")
    @GetMapping("/{usuarioId}")
    public List<ItemCarrito> verCarrito(@PathVariable Long usuarioId) {
        return carritoService.obtenerCarrito(usuarioId);
    }

    @Operation(summary = "Agregar item al carrito")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Item agregado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<ItemCarrito> agregarItem(@RequestBody ItemCarrito item) {
        return new ResponseEntity<>(carritoService.agregarItem(item), HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar cantidad de un item")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cantidad actualizada"),
            @ApiResponse(responseCode = "404", description = "Item no encontrado")
    })
    @PatchMapping("/item/{itemId}")
    public ResponseEntity<ItemCarrito> actualizarCantidad(@PathVariable Long itemId, @RequestBody Map<String, Integer> body) {
        return carritoService.actualizarCantidad(itemId, body.get("cantidad"))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar item del carrito")
    @ApiResponse(responseCode = "204", description = "Item eliminado")
    @DeleteMapping("/item/{itemId}")
    public ResponseEntity<Void> eliminarItem(@PathVariable Long itemId) {
        carritoService.eliminarItem(itemId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Vaciar carrito", description = "Elimina todos los items del carrito de un usuario")
    @ApiResponse(responseCode = "204", description = "Carrito vaciado")
    @DeleteMapping("/{usuarioId}/vaciar")
    public ResponseEntity<Void> vaciarCarrito(@PathVariable Long usuarioId) {
        carritoService.vaciarCarrito(usuarioId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Calcular total del carrito")
    @ApiResponse(responseCode = "200", description = "Total calculado")
    @GetMapping("/{usuarioId}/total")
    public ResponseEntity<Map<String, Double>> calcularTotal(@PathVariable Long usuarioId) {
        Double total = carritoService.calcularTotal(usuarioId);
        return ResponseEntity.ok(Map.of("total", total));
    }
}