package com.universidad.sighc.controller;

import com.universidad.sighc.model.Reserva;
import com.universidad.sighc.model.EstadoReserva;
import com.universidad.sighc.service.ReservaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
@Tag(name = "Reservas", description = "Gestion de reservas de habitaciones")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    @Operation(summary = "Listar reservas", description = "Obtiene el listado completo de reservas registradas")
    public ResponseEntity<List<Reserva>> listar() {
        return ResponseEntity.ok(reservaService.listarTodos());
    }

    @GetMapping("/huesped/{huespedId}")
    @Operation(summary = "Historial del huésped", description = "Obtiene las reservas asociadas a un huésped")
    public ResponseEntity<List<Reserva>> listarPorHuesped(@PathVariable Long huespedId) {
        return ResponseEntity.ok(reservaService.listarPorHuesped(huespedId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener reserva", description = "Obtiene una reserva por su identificador")
    public ResponseEntity<Reserva> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear reserva", description = "Registra una nueva reserva asociando una habitacion y un huesped")
    public ResponseEntity<Reserva> crear(@Valid @RequestBody Reserva reserva) {
        Reserva nuevaReserva = reservaService.guardar(reserva);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaReserva);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar reserva", description = "Actualiza fechas, huésped, habitación y observaciones de una reserva")
    public ResponseEntity<Reserva> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Reserva reserva
    ) {
        return ResponseEntity.ok(reservaService.actualizar(id, reserva));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar estado", description = "Aplica una transición válida al estado de una reserva")
    public ResponseEntity<Reserva> cambiarEstado(
            @PathVariable Long id,
            @RequestParam EstadoReserva estado
    ) {
        return ResponseEntity.ok(reservaService.cambiarEstado(id, estado));
    }

    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar reserva", description = "Cancela una reserva y libera la habitación")
    public ResponseEntity<Reserva> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.cancelar(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar reserva", description = "Elimina una reserva por su identificador")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        reservaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
