package com.universidad.sighc.controller;

import com.universidad.sighc.model.Huesped;
import com.universidad.sighc.service.HuespedService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/huespedes")
@Tag(name = "Huéspedes", description = "Gestión de huéspedes y clientes del hotel")
public class HuespedController {

    private final HuespedService huespedService;

    public HuespedController(HuespedService huespedService) {
        this.huespedService = huespedService;
    }

    @GetMapping
    @Operation(summary = "Listar huéspedes", description = "Obtiene todos los huéspedes registrados")
    public ResponseEntity<List<Huesped>> listar() {
        return ResponseEntity.ok(huespedService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener huésped", description = "Obtiene un huésped por su identificador")
    public ResponseEntity<Huesped> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(huespedService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear huésped", description = "Registra la información de un nuevo huésped")
    public ResponseEntity<Huesped> crear(@Valid @RequestBody Huesped huesped) {
        return ResponseEntity.status(HttpStatus.CREATED).body(huespedService.guardar(huesped));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar huésped", description = "Actualiza los datos de un huésped existente")
    public ResponseEntity<Huesped> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Huesped huesped
    ) {
        return ResponseEntity.ok(huespedService.actualizar(id, huesped));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar huésped", description = "Elimina un huésped por su identificador")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        huespedService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
