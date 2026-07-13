package com.universidad.sighc.service;

import com.universidad.sighc.model.Reserva;
import com.universidad.sighc.model.EstadoReserva;

import java.util.List;

public interface ReservaService {
    List<Reserva> listarTodos();
    List<Reserva> listarPorHuesped(Long huespedId);
    Reserva obtenerPorId(Long id);
    Reserva guardar(Reserva reserva);
    Reserva actualizar(Long id, Reserva reserva);
    Reserva cambiarEstado(Long id, EstadoReserva estado);
    Reserva cancelar(Long id);
    void eliminar(Long id);
}
