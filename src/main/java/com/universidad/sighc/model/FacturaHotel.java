package com.universidad.sighc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "facturas_hotel")
public class FacturaHotel extends Comprobante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long facturaHotelId;
    @NotNull
    @OneToOne(optional = false)
    @JoinColumn(name = "reserva_id", nullable = false, unique = true)
    private Reserva reserva;

    public Long getFacturaHotelId() {
        return this.facturaHotelId;
    }

    public Reserva getReserva() {
        return this.reserva;
    }

    public void setFacturaHotelId(final Long facturaHotelId) {
        this.facturaHotelId = facturaHotelId;
    }

    public void setReserva(final Reserva reserva) {
        this.reserva = reserva;
    }

    public FacturaHotel() {
    }
}
