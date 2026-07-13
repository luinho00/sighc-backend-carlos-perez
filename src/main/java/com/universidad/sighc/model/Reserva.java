package com.universidad.sighc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "reservas")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservaId;
    @NotNull
    @Column(nullable = false)
    private LocalDate fechaInicio;
    @NotNull
    @Column(nullable = false)
    private LocalDate fechaFin;
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoReserva estado = EstadoReserva.PRE_RESERVA;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;
    @Column(length = 300)
    private String observaciones;
    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "habitacion_id", nullable = false)
    private Habitacion habitacion;
    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "huesped_id", nullable = false)
    private Huesped huesped;

    public Long getReservaId() {
        return this.reservaId;
    }

    public LocalDate getFechaInicio() {
        return this.fechaInicio;
    }

    public LocalDate getFechaFin() {
        return this.fechaFin;
    }

    public EstadoReserva getEstado() {
        return this.estado;
    }

    public BigDecimal getTotal() {
        return this.total;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public Habitacion getHabitacion() {
        return this.habitacion;
    }

    public Huesped getHuesped() {
        return this.huesped;
    }

    public void setReservaId(final Long reservaId) {
        this.reservaId = reservaId;
    }

    public void setFechaInicio(final LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaFin(final LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public void setEstado(final EstadoReserva estado) {
        this.estado = estado;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
    }

    public void setObservaciones(final String observaciones) {
        this.observaciones = observaciones;
    }

    public void setHabitacion(final Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public void setHuesped(final Huesped huesped) {
        this.huesped = huesped;
    }

    public Reserva() {
    }
}
