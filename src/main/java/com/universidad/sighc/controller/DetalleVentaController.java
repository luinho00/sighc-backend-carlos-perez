package com.universidad.sighc.controller;

import com.universidad.sighc.model.DetalleVenta;
import com.universidad.sighc.service.DetalleVentaService;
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
@RequestMapping("/api/v1/detalles-venta")
@Tag(name = "Detalles de venta", description = "Gestión de líneas de productos de una venta")
public class DetalleVentaController {

    private final DetalleVentaService detalleVentaService;

    public DetalleVentaController(DetalleVentaService detalleVentaService) {
        this.detalleVentaService = detalleVentaService;
    }

    @GetMapping
    @Operation(summary = "Listar detalles", description = "Obtiene todos los detalles de venta")
    public ResponseEntity<List<DetalleVenta>> listar() {
        return ResponseEntity.ok(detalleVentaService.listarTodos());
    }

    @GetMapping("/venta/{ventaId}")
    @Operation(summary = "Listar por venta", description = "Obtiene los detalles asociados a una venta")
    public ResponseEntity<List<DetalleVenta>> listarPorVenta(@PathVariable Long ventaId) {
        return ResponseEntity.ok(detalleVentaService.listarPorVenta(ventaId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle", description = "Obtiene un detalle de venta por identificador")
    public ResponseEntity<DetalleVenta> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(detalleVentaService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear detalle", description = "Agrega un producto a una venta y ajusta el inventario")
    public ResponseEntity<DetalleVenta> crear(@Valid @RequestBody DetalleVenta detalleVenta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleVentaService.guardar(detalleVenta));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar detalle", description = "Actualiza una línea de venta y recalcula el inventario")
    public ResponseEntity<DetalleVenta> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody DetalleVenta detalleVenta
    ) {
        return ResponseEntity.ok(detalleVentaService.actualizar(id, detalleVenta));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar detalle", description = "Elimina una línea de venta y restaura el inventario")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detalleVentaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
