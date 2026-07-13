package com.universidad.sighc.controller;

import com.universidad.sighc.model.Caja;
import com.universidad.sighc.service.CajaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cajas")
@Tag(name = "Cajas", description = "Apertura, arqueo y cierre de cajas del minimercado")
public class CajaController {

    private final CajaService cajaService;

    public CajaController(CajaService cajaService) {
        this.cajaService = cajaService;
    }

    @GetMapping
    @Operation(summary = "Listar cajas", description = "Obtiene todas las aperturas y cierres de caja")
    public ResponseEntity<List<Caja>> listar() {
        return ResponseEntity.ok(cajaService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener caja", description = "Obtiene una caja por su identificador")
    public ResponseEntity<Caja> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(cajaService.obtenerPorId(id));
    }

    @PostMapping("/abrir")
    @Operation(summary = "Abrir caja", description = "Registra la apertura de caja para un usuario")
    public ResponseEntity<Caja> abrir(@Valid @RequestBody Caja caja) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cajaService.abrir(caja));
    }

    @PatchMapping("/{id}/cerrar")
    @Operation(summary = "Cerrar caja", description = "Realiza el arqueo ciego y calcula la diferencia de caja")
    public ResponseEntity<Caja> cerrar(
            @PathVariable Long id,
            @RequestParam BigDecimal montoContado
    ) {
        return ResponseEntity.ok(cajaService.cerrar(id, montoContado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar caja", description = "Elimina un registro de caja que ya se encuentre cerrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cajaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
