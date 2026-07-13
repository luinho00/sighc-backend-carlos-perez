package com.universidad.sighc.service;

import com.universidad.sighc.model.Habitacion;

import java.util.List;
import java.time.LocalDate;

public interface HabitacionService {
    List<Habitacion> listarTodos();
    List<Habitacion> listarDisponibles(LocalDate fechaInicio, LocalDate fechaFin);
    Habitacion obtenerPorId(Long id);
    Habitacion guardar(Habitacion habitacion);
    Habitacion actualizar(Long id, Habitacion habitacion);
    void eliminar(Long id);
}
