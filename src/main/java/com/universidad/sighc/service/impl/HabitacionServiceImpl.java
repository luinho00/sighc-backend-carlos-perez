package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.EstadoHabitacion;
import com.universidad.sighc.model.EstadoReserva;
import com.universidad.sighc.model.Habitacion;
import com.universidad.sighc.repository.HabitacionRepository;
import com.universidad.sighc.repository.ReservaRepository;
import com.universidad.sighc.service.HabitacionService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class HabitacionServiceImpl implements HabitacionService {

    private static final List<EstadoReserva> ESTADOS_NO_BLOQUEANTES =
            List.of(EstadoReserva.CANCELADA, EstadoReserva.CHECK_OUT);

    private final HabitacionRepository habitacionRepository;
    private final ReservaRepository reservaRepository;

    public HabitacionServiceImpl(
            HabitacionRepository habitacionRepository,
            ReservaRepository reservaRepository
    ) {
        this.habitacionRepository = habitacionRepository;
        this.reservaRepository = reservaRepository;
    }

    @Override
    public List<Habitacion> listarTodos() {
        return habitacionRepository.findAll();
    }

    @Override
    public List<Habitacion> listarDisponibles(LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaInicio == null || fechaFin == null || !fechaFin.isAfter(fechaInicio)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de fin debe ser posterior a la fecha de inicio"
            );
        }
        return habitacionRepository.findAll().stream()
                .filter(habitacion -> habitacion.getEstado() != EstadoHabitacion.MANTENIMIENTO)
                .filter(habitacion -> habitacion.getEstado() != EstadoHabitacion.OCUPADA)
                .filter(habitacion -> !reservaRepository
                        .existsByHabitacionHabitacionIdAndEstadoNotInAndFechaInicioLessThanAndFechaFinGreaterThan(
                                habitacion.getHabitacionId(),
                                ESTADOS_NO_BLOQUEANTES,
                                fechaFin,
                                fechaInicio
                        ))
                .toList();
    }

    @Override
    public Habitacion obtenerPorId(Long id) {
        return habitacionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Habitación no encontrada"
                ));
    }

    @Override
    public Habitacion guardar(Habitacion habitacion) {
        validarNumeroUnico(habitacion.getNumHabitacion(), -1L);
        habitacion.setHabitacionId(null);
        return habitacionRepository.save(habitacion);
    }

    @Override
    public Habitacion actualizar(Long id, Habitacion habitacion) {
        Habitacion existente = obtenerPorId(id);
        validarNumeroUnico(habitacion.getNumHabitacion(), id);
        existente.setNumHabitacion(habitacion.getNumHabitacion());
        existente.setTipo(habitacion.getTipo());
        existente.setEstado(habitacion.getEstado());
        existente.setTarifaNoche(habitacion.getTarifaNoche());
        existente.setCapacidad(habitacion.getCapacidad());
        return habitacionRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        habitacionRepository.delete(obtenerPorId(id));
    }

    private void validarNumeroUnico(String numero, Long idExcluido) {
        if (habitacionRepository.existsByNumHabitacionIgnoreCaseAndHabitacionIdNot(numero, idExcluido)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe una habitación con ese número"
            );
        }
    }
}
