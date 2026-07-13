package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.EstadoComprobante;
import com.universidad.sighc.model.FacturaHotel;
import com.universidad.sighc.model.Reserva;
import com.universidad.sighc.repository.FacturaHotelRepository;
import com.universidad.sighc.repository.ReservaRepository;
import com.universidad.sighc.service.FacturaHotelService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class FacturaHotelServiceImpl implements FacturaHotelService {

    private final FacturaHotelRepository facturaHotelRepository;
    private final ReservaRepository reservaRepository;

    public FacturaHotelServiceImpl(
            FacturaHotelRepository facturaHotelRepository,
            ReservaRepository reservaRepository
    ) {
        this.facturaHotelRepository = facturaHotelRepository;
        this.reservaRepository = reservaRepository;
    }

    @Override
    public List<FacturaHotel> listarTodos() {
        return facturaHotelRepository.findAll();
    }

    @Override
    public FacturaHotel obtenerPorId(Long id) {
        return facturaHotelRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Factura de hotel no encontrada"
                ));
    }

    @Override
    public FacturaHotel guardar(FacturaHotel facturaHotel) {
        Reserva reserva = obtenerReserva(facturaHotel);
        if (facturaHotelRepository.existsByReservaReservaId(reserva.getReservaId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La reserva ya tiene una factura");
        }
        facturaHotel.setFacturaHotelId(null);
        facturaHotel.setReserva(reserva);
        facturaHotel.setNumeroComprobante("HOT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        facturaHotel.setFechaEmision(LocalDateTime.now());
        facturaHotel.setEstado(
                facturaHotel.getEstado() == null ? EstadoComprobante.PENDIENTE : facturaHotel.getEstado()
        );
        calcularTotales(facturaHotel, reserva);
        return facturaHotelRepository.save(facturaHotel);
    }

    @Override
    public FacturaHotel actualizar(Long id, FacturaHotel facturaHotel) {
        FacturaHotel existente = obtenerPorId(id);
        Reserva reserva = obtenerReserva(facturaHotel);
        if (facturaHotelRepository.existsByReservaReservaIdAndFacturaHotelIdNot(reserva.getReservaId(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La reserva ya tiene una factura");
        }
        existente.setReserva(reserva);
        existente.setImpuestos(valorSeguro(facturaHotel.getImpuestos()));
        existente.setEstado(facturaHotel.getEstado() == null ? existente.getEstado() : facturaHotel.getEstado());
        existente.setUsuarioId(facturaHotel.getUsuarioId());
        calcularTotales(existente, reserva);
        return facturaHotelRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        facturaHotelRepository.delete(obtenerPorId(id));
    }

    private Reserva obtenerReserva(FacturaHotel facturaHotel) {
        if (facturaHotel.getUsuarioId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar el usuario");
        }
        if (facturaHotel.getReserva() == null || facturaHotel.getReserva().getReservaId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar la reserva");
        }
        return reservaRepository.findById(facturaHotel.getReserva().getReservaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reserva no encontrada"));
    }

    private void calcularTotales(FacturaHotel facturaHotel, Reserva reserva) {
        BigDecimal subtotal = reserva.getTotal();
        BigDecimal impuestos = valorSeguro(facturaHotel.getImpuestos());
        facturaHotel.setSubtotal(subtotal);
        facturaHotel.setImpuestos(impuestos);
        facturaHotel.setTotal(subtotal.add(impuestos));
    }

    private BigDecimal valorSeguro(BigDecimal valor) {
        return valor == null ? BigDecimal.ZERO : valor;
    }
}
