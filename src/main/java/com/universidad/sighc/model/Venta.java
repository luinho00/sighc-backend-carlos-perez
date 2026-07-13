package com.universidad.sighc.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ventas")
public class Venta extends Comprobante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ventaId;
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private MetodoPago metodoPago;
    @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal descuento = BigDecimal.ZERO;
    @Valid
    @NotEmpty
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleVenta> detalles = new ArrayList<>();

    public Long getVentaId() {
        return this.ventaId;
    }

    public MetodoPago getMetodoPago() {
        return this.metodoPago;
    }

    public BigDecimal getDescuento() {
        return this.descuento;
    }

    public List<DetalleVenta> getDetalles() {
        return this.detalles;
    }

    public void setVentaId(final Long ventaId) {
        this.ventaId = ventaId;
    }

    public void setMetodoPago(final MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public void setDescuento(final BigDecimal descuento) {
        this.descuento = descuento;
    }

    public void setDetalles(final List<DetalleVenta> detalles) {
        this.detalles = detalles;
    }

    public Venta() {
    }
}
