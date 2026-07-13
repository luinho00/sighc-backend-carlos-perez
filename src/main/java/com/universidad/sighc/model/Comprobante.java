package com.universidad.sighc.model;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@MappedSuperclass
public abstract class Comprobante {
    @Column(nullable = false, unique = true, length = 40)
    private String numeroComprobante;
    @Column(nullable = false)
    private LocalDateTime fechaEmision;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal = BigDecimal.ZERO;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal impuestos = BigDecimal.ZERO;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoComprobante estado = EstadoComprobante.PENDIENTE;
    @Column(nullable = false)
    private Long usuarioId;

    @PrePersist
    protected void asignarValoresIniciales() {
        if (fechaEmision == null) {
            fechaEmision = LocalDateTime.now();
        }
        if (estado == null) {
            estado = EstadoComprobante.PENDIENTE;
        }
    }

    public String getNumeroComprobante() {
        return this.numeroComprobante;
    }

    public LocalDateTime getFechaEmision() {
        return this.fechaEmision;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public BigDecimal getImpuestos() {
        return this.impuestos;
    }

    public BigDecimal getTotal() {
        return this.total;
    }

    public EstadoComprobante getEstado() {
        return this.estado;
    }

    public Long getUsuarioId() {
        return this.usuarioId;
    }

    public void setNumeroComprobante(final String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }

    public void setFechaEmision(final LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public void setSubtotal(final BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public void setImpuestos(final BigDecimal impuestos) {
        this.impuestos = impuestos;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
    }

    public void setEstado(final EstadoComprobante estado) {
        this.estado = estado;
    }

    public void setUsuarioId(final Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}
