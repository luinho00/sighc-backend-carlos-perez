package com.universidad.sighc.controller;

import com.universidad.sighc.model.Habitacion;
import com.universidad.sighc.service.HabitacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/habitaciones")
@Tag(name = "Habitaciones", description = "Gestion de habitaciones del hotel")
public class HabitacionController {

    private final HabitacionService habitacionService;

    public HabitacionController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    @GetMapping
    @Operation(summary = "Listar habitaciones", description = "Obtiene el listado completo de habitaciones registradas")
    public ResponseEntity<List<Habitacion>> listar() {
        return ResponseEntity.ok(habitacionService.listarTodos());
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Consultar disponibilidad", description = "Obtiene habitaciones disponibles para un rango de fechas")
    public ResponseEntity<List<Habitacion>> listarDisponibles(
            @RequestParam LocalDate fechaInicio,
            @RequestParam LocalDate fechaFin
    ) {
        return ResponseEntity.ok(habitacionService.listarDisponibles(fechaInicio, fechaFin));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener habitación", description = "Obtiene una habitación por su identificador")
    public ResponseEntity<Habitacion> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(habitacionService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear habitacion", description = "Registra una nueva habitacion en el sistema")
    public ResponseEntity<Habitacion> crear(@Valid @RequestBody Habitacion habitacion) {
        Habitacion nuevaHabitacion = habitacionService.guardar(habitacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaHabitacion);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar habitación", description = "Actualiza los datos de una habitación existente")
    public ResponseEntity<Habitacion> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Habitacion habitacion
    ) {
        return ResponseEntity.ok(habitacionService.actualizar(id, habitacion));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar habitación", description = "Elimina una habitación por su identificador")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        habitacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
