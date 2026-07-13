package com.universidad.sighc.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_ventas")
public class DetalleVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long detalleVentaId;
    @NotNull
    @Min(1)
    @Column(nullable = false)
    private Integer cantidad;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioUnitario = BigDecimal.ZERO;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal = BigDecimal.ZERO;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(optional = false)
    @JoinColumn(name = "venta_id", nullable = false)
    private Venta venta;
    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    public Long getDetalleVentaId() {
        return this.detalleVentaId;
    }

    public Integer getCantidad() {
        return this.cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return this.precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public Venta getVenta() {
        return this.venta;
    }

    public Producto getProducto() {
        return this.producto;
    }

    public void setDetalleVentaId(final Long detalleVentaId) {
        this.detalleVentaId = detalleVentaId;
    }

    public void setCantidad(final Integer cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(final BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public void setSubtotal(final BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    public void setVenta(final Venta venta) {
        this.venta = venta;
    }

    public void setProducto(final Producto producto) {
        this.producto = producto;
    }

    public DetalleVenta() {
    }
}
