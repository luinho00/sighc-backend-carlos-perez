package com.universidad.sighc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

@Entity
@Table(name = "habitaciones")
public class Habitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long habitacionId;
    @NotBlank
    @Column(nullable = false, unique = true, length = 20)
    private String numHabitacion;
    @NotBlank
    @Column(nullable = false, length = 50)
    private String tipo;
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoHabitacion estado = EstadoHabitacion.DISPONIBLE;
    @NotNull
    @Positive
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal tarifaNoche;
    @NotNull
    @Min(1)
    @Column(nullable = false)
    private Integer capacidad = 1;

    public Long getHabitacionId() {
        return this.habitacionId;
    }

    public String getNumHabitacion() {
        return this.numHabitacion;
    }

    public String getTipo() {
        return this.tipo;
    }

    public EstadoHabitacion getEstado() {
        return this.estado;
    }

    public BigDecimal getTarifaNoche() {
        return this.tarifaNoche;
    }

    public Integer getCapacidad() {
        return this.capacidad;
    }

    public void setHabitacionId(final Long habitacionId) {
        this.habitacionId = habitacionId;
    }

    public void setNumHabitacion(final String numHabitacion) {
        this.numHabitacion = numHabitacion;
    }

    public void setTipo(final String tipo) {
        this.tipo = tipo;
    }

    public void setEstado(final EstadoHabitacion estado) {
        this.estado = estado;
    }

    public void setTarifaNoche(final BigDecimal tarifaNoche) {
        this.tarifaNoche = tarifaNoche;
    }

    public void setCapacidad(final Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Habitacion() {
    }
}
