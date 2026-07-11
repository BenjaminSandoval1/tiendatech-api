package com.tiendatech.tiendatech_api.controller;

import com.tiendatech.tiendatech_api.model.Notificacion;
import com.tiendatech.tiendatech_api.service.NotificacionService;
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
@RequestMapping("/api/v1/notificaciones")
@Tag(name = "Notificaciones", description = "Gestión de notificaciones del sistema")
public class NotificacionController {

    private final NotificacionService notificacionService;

    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }

    @Operation(summary = "Listar notificaciones")
    @ApiResponse(responseCode = "200", description = "Lista obtenida")
    @GetMapping
    public List<Notificacion> listar() { return notificacionService.listar(); }

    @Operation(summary = "Notificaciones por usuario")
    @ApiResponse(responseCode = "200", description = "Notificaciones obtenidas")
    @GetMapping("/usuario/{usuarioId}")
    public List<Notificacion> porUsuario(@PathVariable Long usuarioId) {
        return notificacionService.obtenerPorUsuario(usuarioId);
    }

    @Operation(summary = "Notificaciones no leídas por usuario")
    @ApiResponse(responseCode = "200", description = "No leídas obtenidas")
    @GetMapping("/usuario/{usuarioId}/no-leidas")
    public List<Notificacion> noLeidas(@PathVariable Long usuarioId) {
        return notificacionService.obtenerNoLeidas(usuarioId);
    }

    @Operation(summary = "Contar notificaciones no leídas")
    @ApiResponse(responseCode = "200", description = "Conteo obtenido")
    @GetMapping("/usuario/{usuarioId}/contar-no-leidas")
    public ResponseEntity<Map<String, Long>> contarNoLeidas(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(Map.of("noLeidas", notificacionService.contarNoLeidas(usuarioId)));
    }

    @Operation(summary = "Crear notificación")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Notificación creada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    public ResponseEntity<Notificacion> crear(@RequestBody Notificacion notificacion) {
        return new ResponseEntity<>(notificacionService.crear(notificacion), HttpStatus.CREATED);
    }

    @Operation(summary = "Marcar notificación como leída")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Marcada como leída"),
            @ApiResponse(responseCode = "404", description = "No encontrada")
    })
    @PatchMapping("/{id}/leer")
    public ResponseEntity<Notificacion> marcarLeida(@PathVariable Long id) {
        return notificacionService.marcarLeida(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Marcar todas como leídas")
    @ApiResponse(responseCode = "204", description = "Todas marcadas como leídas")
    @PatchMapping("/usuario/{usuarioId}/leer-todas")
    public ResponseEntity<Void> marcarTodasLeidas(@PathVariable Long usuarioId) {
        notificacionService.marcarTodasLeidas(usuarioId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Eliminar notificación")
    @ApiResponse(responseCode = "204", description = "Eliminada correctamente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        notificacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}