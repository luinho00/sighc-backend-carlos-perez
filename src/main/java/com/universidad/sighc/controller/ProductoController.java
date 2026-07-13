package com.universidad.sighc.controller;

import com.universidad.sighc.model.Producto;
import com.universidad.sighc.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@Tag(name = "Productos", description = "Gestion de productos del minimercado")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    @Operation(summary = "Listar productos", description = "Obtiene el listado completo de productos registrados")
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @GetMapping("/stock-bajo")
    @Operation(summary = "Listar stock bajo", description = "Obtiene productos cuyo stock alcanzó el nivel mínimo")
    public ResponseEntity<List<Producto>> listarStockBajo() {
        return ResponseEntity.ok(productoService.listarStockBajo());
    }

    @GetMapping("/codigo/{codigoBarras}")
    @Operation(summary = "Buscar por código", description = "Obtiene un producto mediante su código de barras")
    public ResponseEntity<Producto> obtenerPorCodigo(@PathVariable String codigoBarras) {
        return ResponseEntity.ok(productoService.obtenerPorCodigoBarras(codigoBarras));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto", description = "Obtiene un producto por su identificador")
    public ResponseEntity<Producto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear producto", description = "Registra un nuevo producto asociado a una categoria")
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        Producto nuevoProducto = productoService.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto", description = "Actualiza los datos e inventario de un producto")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Producto producto
    ) {
        return ResponseEntity.ok(productoService.actualizar(id, producto));
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Ajustar stock", description = "Aumenta o disminuye el stock de un producto")
    public ResponseEntity<Producto> ajustarStock(
            @PathVariable Long id,
            @RequestParam Integer cantidad
    ) {
        return ResponseEntity.ok(productoService.ajustarStock(id, cantidad));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Elimina un producto por su identificador")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
