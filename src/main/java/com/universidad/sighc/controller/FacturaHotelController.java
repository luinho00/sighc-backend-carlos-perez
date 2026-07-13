package com.universidad.sighc.controller;

import com.universidad.sighc.model.FacturaHotel;
import com.universidad.sighc.service.FacturaHotelService;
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
@RequestMapping("/api/v1/facturas-hotel")
@Tag(name = "Facturación hotelera", description = "Gestión de comprobantes asociados a reservas")
public class FacturaHotelController {

    private final FacturaHotelService facturaHotelService;

    public FacturaHotelController(FacturaHotelService facturaHotelService) {
        this.facturaHotelService = facturaHotelService;
    }

    @GetMapping
    @Operation(summary = "Listar facturas", description = "Obtiene todas las facturas del hotel")
    public ResponseEntity<List<FacturaHotel>> listar() {
        return ResponseEntity.ok(facturaHotelService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener factura", description = "Obtiene una factura hotelera por identificador")
    public ResponseEntity<FacturaHotel> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(facturaHotelService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Emitir factura", description = "Emite una factura para una reserva y calcula sus totales")
    public ResponseEntity<FacturaHotel> crear(@Valid @RequestBody FacturaHotel facturaHotel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(facturaHotelService.guardar(facturaHotel));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar factura", description = "Actualiza el estado e impuestos de una factura hotelera")
    public ResponseEntity<FacturaHotel> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody FacturaHotel facturaHotel
    ) {
        return ResponseEntity.ok(facturaHotelService.actualizar(id, facturaHotel));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar factura", description = "Elimina una factura hotelera por identificador")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        facturaHotelService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
