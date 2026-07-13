package com.universidad.sighc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productoId;
    @NotBlank
    @Column(nullable = false, length = 120)
    private String nombreProducto;
    @NotBlank
    @Column(nullable = false, unique = true, length = 30)
    private String codigoBarras;
    @NotNull
    @Positive
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;
    @PositiveOrZero
    @Column(precision = 12, scale = 2)
    private BigDecimal costo = BigDecimal.ZERO;
    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Integer stockActual = 0;
    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Integer stockMinimo = 0;
    private LocalDate fechaCaducidad;
    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
    @ManyToOne
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;

    public Long getProductoId() {
        return this.productoId;
    }

    public String getNombreProducto() {
        return this.nombreProducto;
    }

    public String getCodigoBarras() {
        return this.codigoBarras;
    }

    public BigDecimal getPrecio() {
        return this.precio;
    }

    public BigDecimal getCosto() {
        return this.costo;
    }

    public Integer getStockActual() {
        return this.stockActual;
    }

    public Integer getStockMinimo() {
        return this.stockMinimo;
    }

    public LocalDate getFechaCaducidad() {
        return this.fechaCaducidad;
    }

    public Categoria getCategoria() {
        return this.categoria;
    }

    public Proveedor getProveedor() {
        return this.proveedor;
    }

    public void setProductoId(final Long productoId) {
        this.productoId = productoId;
    }

    public void setNombreProducto(final String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setCodigoBarras(final String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public void setPrecio(final BigDecimal precio) {
        this.precio = precio;
    }

    public void setCosto(final BigDecimal costo) {
        this.costo = costo;
    }

    public void setStockActual(final Integer stockActual) {
        this.stockActual = stockActual;
    }

    public void setStockMinimo(final Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public void setFechaCaducidad(final LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public void setCategoria(final Categoria categoria) {
        this.categoria = categoria;
    }

    public void setProveedor(final Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Producto() {
    }
}
