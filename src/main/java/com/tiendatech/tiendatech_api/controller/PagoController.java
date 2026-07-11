package com.tiendatech.tiendatech_api.controller;

import com.tiendatech.tiendatech_api.model.Pago;
import com.tiendatech.tiendatech_api.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pagos")
@Tag(name = "Pagos", description = "Gestión de pagos de pedidos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @Operation(summary = "Listar pagos")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping
    public List<Pago> listar() { return pagoService.listar(); }

    @Operation(summary = "Obtener pago por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pago encontrado"),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Pago> obtener(@PathVariable Long id) {
        return pagoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Obtener pagos por pedido")
    @ApiResponse(responseCode = "200", description = "Pagos del pedido obtenidos")
    @GetMapping("/pedido/{pedidoId}")
    public List<Pago> obtenerPorPedido(@PathVariable Long pedidoId) {
        return pagoService.obtenerPorPedido(pedidoId);
    }

    @Operation(summary = "Registrar pago", description = "Registra un nuevo pago asociado a un pedido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Pago registrado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<Pago> registrar(@RequestBody Pago pago) {
        return new ResponseEntity<>(pagoService.registrar(pago), HttpStatus.CREATED);
    }

    @Operation(summary = "Aprobar pago")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pago aprobado"),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    })
    @PatchMapping("/{id}/aprobar")
    public ResponseEntity<Pago> aprobar(@PathVariable Long id) {
        return pagoService.aprobar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Rechazar pago")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pago rechazado"),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    })
    @PatchMapping("/{id}/rechazar")
    public ResponseEntity<Pago> rechazar(@PathVariable Long id) {
        return pagoService.rechazar(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}