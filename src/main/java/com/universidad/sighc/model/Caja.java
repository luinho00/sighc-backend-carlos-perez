package com.universidad.sighc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cajas")
public class Caja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cajaId;
    @NotNull
    @Column(nullable = false)
    private Long usuarioId;
    @Column(nullable = false)
    private LocalDateTime fechaApertura;
    private LocalDateTime fechaCierre;
    @NotNull
    @PositiveOrZero
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal montoInicial = BigDecimal.ZERO;
    @Column(precision = 12, scale = 2)
    private BigDecimal montoEsperado;
    @Column(precision = 12, scale = 2)
    private BigDecimal montoContado;
    @Column(precision = 12, scale = 2)
    private BigDecimal diferencia;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoCaja estado = EstadoCaja.ABIERTA;

    public Long getCajaId() {
        return this.cajaId;
    }

    public Long getUsuarioId() {
        return this.usuarioId;
    }

    public LocalDateTime getFechaApertura() {
        return this.fechaApertura;
    }

    public LocalDateTime getFechaCierre() {
        return this.fechaCierre;
    }

    public BigDecimal getMontoInicial() {
        return this.montoInicial;
    }

    public BigDecimal getMontoEsperado() {
        return this.montoEsperado;
    }

    public BigDecimal getMontoContado() {
        return this.montoContado;
    }

    public BigDecimal getDiferencia() {
        return this.diferencia;
    }

    public EstadoCaja getEstado() {
        return this.estado;
    }

    public void setCajaId(final Long cajaId) {
        this.cajaId = cajaId;
    }

    public void setUsuarioId(final Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setFechaApertura(final LocalDateTime fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public void setFechaCierre(final LocalDateTime fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public void setMontoInicial(final BigDecimal montoInicial) {
        this.montoInicial = montoInicial;
    }

    public void setMontoEsperado(final BigDecimal montoEsperado) {
        this.montoEsperado = montoEsperado;
    }

    public void setMontoContado(final BigDecimal montoContado) {
        this.montoContado = montoContado;
    }

    public void setDiferencia(final BigDecimal diferencia) {
        this.diferencia = diferencia;
    }

    public void setEstado(final EstadoCaja estado) {
        this.estado = estado;
    }

    public Caja() {
    }
}
