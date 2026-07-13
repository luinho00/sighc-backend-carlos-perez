package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.EstadoHabitacion;
import com.universidad.sighc.model.EstadoReserva;
import com.universidad.sighc.model.Habitacion;
import com.universidad.sighc.model.Huesped;
import com.universidad.sighc.model.Reserva;
import com.universidad.sighc.repository.HabitacionRepository;
import com.universidad.sighc.repository.HuespedRepository;
import com.universidad.sighc.repository.ReservaRepository;
import com.universidad.sighc.service.ReservaService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;

@Service
public class ReservaServiceImpl implements ReservaService {

    private static final List<EstadoReserva> ESTADOS_NO_BLOQUEANTES =
            List.of(EstadoReserva.CANCELADA, EstadoReserva.CHECK_OUT);

    private final ReservaRepository reservaRepository;
    private final HabitacionRepository habitacionRepository;
    private final HuespedRepository huespedRepository;

    public ReservaServiceImpl(
            ReservaRepository reservaRepository,
            HabitacionRepository habitacionRepository,
            HuespedRepository huespedRepository
    ) {
        this.reservaRepository = reservaRepository;
        this.habitacionRepository = habitacionRepository;
        this.huespedRepository = huespedRepository;
    }

    @Override
    public List<Reserva> listarTodos() {
        return reservaRepository.findAll();
    }

    @Override
    public List<Reserva> listarPorHuesped(Long huespedId) {
        return reservaRepository.findByHuespedHuespedId(huespedId);
    }

    @Override
    public Reserva obtenerPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Reserva no encontrada"
                ));
    }

    @Override
    @Transactional
    public Reserva guardar(Reserva reserva) {
        Habitacion habitacion = obtenerHabitacion(reserva);
        Huesped huesped = obtenerHuesped(reserva);
        validarFechas(reserva.getFechaInicio(), reserva.getFechaFin());
        verificarDisponibilidad(habitacion.getHabitacionId(), null, reserva.getFechaInicio(), reserva.getFechaFin());

        reserva.setReservaId(null);
        reserva.setHabitacion(habitacion);
        reserva.setHuesped(huesped);
        reserva.setEstado(reserva.getEstado() == null ? EstadoReserva.PRE_RESERVA : reserva.getEstado());
        reserva.setTotal(calcularTotal(habitacion, reserva.getFechaInicio(), reserva.getFechaFin()));
        habitacion.setEstado(EstadoHabitacion.RESERVADA);
        habitacionRepository.save(habitacion);
        return reservaRepository.save(reserva);
    }

    @Override
    @Transactional
    public Reserva actualizar(Long id, Reserva reserva) {
        Reserva existente = obtenerPorId(id);
        Habitacion habitacion = obtenerHabitacion(reserva);
        Huesped huesped = obtenerHuesped(reserva);
        validarFechas(reserva.getFechaInicio(), reserva.getFechaFin());
        verificarDisponibilidad(habitacion.getHabitacionId(), id, reserva.getFechaInicio(), reserva.getFechaFin());

        existente.setFechaInicio(reserva.getFechaInicio());
        existente.setFechaFin(reserva.getFechaFin());
        existente.setHabitacion(habitacion);
        existente.setHuesped(huesped);
        existente.setObservaciones(reserva.getObservaciones());
        existente.setTotal(calcularTotal(habitacion, reserva.getFechaInicio(), reserva.getFechaFin()));
        return reservaRepository.save(existente);
    }

    @Override
    @Transactional
    public Reserva cambiarEstado(Long id, EstadoReserva nuevoEstado) {
        Reserva reserva = obtenerPorId(id);
        validarTransicion(reserva.getEstado(), nuevoEstado);
        reserva.setEstado(nuevoEstado);
        actualizarEstadoHabitacion(reserva.getHabitacion(), nuevoEstado);
        return reservaRepository.save(reserva);
    }

    @Override
    public Reserva cancelar(Long id) {
        return cambiarEstado(id, EstadoReserva.CANCELADA);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Reserva reserva = obtenerPorId(id);
        Habitacion habitacion = reserva.getHabitacion();
        reservaRepository.delete(reserva);
        habitacion.setEstado(EstadoHabitacion.DISPONIBLE);
        habitacionRepository.save(habitacion);
    }

    private Habitacion obtenerHabitacion(Reserva reserva) {
        if (reserva.getHabitacion() == null || reserva.getHabitacion().getHabitacionId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar la habitación");
        }
        return habitacionRepository.findById(reserva.getHabitacion().getHabitacionId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Habitación no encontrada"
                ));
    }

    private Huesped obtenerHuesped(Reserva reserva) {
        if (reserva.getHuesped() == null || reserva.getHuesped().getHuespedId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar el huésped");
        }
        return huespedRepository.findById(reserva.getHuesped().getHuespedId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Huésped no encontrado"
                ));
    }

    private void validarFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaInicio == null || fechaFin == null || !fechaFin.isAfter(fechaInicio)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de fin debe ser posterior a la fecha de inicio"
            );
        }
    }

    private void verificarDisponibilidad(
            Long habitacionId,
            Long reservaId,
            LocalDate fechaInicio,
            LocalDate fechaFin
    ) {
        boolean ocupada = reservaId == null
                ? reservaRepository
                .existsByHabitacionHabitacionIdAndEstadoNotInAndFechaInicioLessThanAndFechaFinGreaterThan(
                        habitacionId,
                        ESTADOS_NO_BLOQUEANTES,
                        fechaFin,
                        fechaInicio
                )
                : reservaRepository
                .existsByHabitacionHabitacionIdAndReservaIdNotAndEstadoNotInAndFechaInicioLessThanAndFechaFinGreaterThan(
                        habitacionId,
                        reservaId,
                        ESTADOS_NO_BLOQUEANTES,
                        fechaFin,
                        fechaInicio
                );
        if (ocupada) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La habitación no está disponible para las fechas indicadas"
            );
        }
    }

    private BigDecimal calcularTotal(Habitacion habitacion, LocalDate inicio, LocalDate fin) {
        long noches = ChronoUnit.DAYS.between(inicio, fin);
        return habitacion.getTarifaNoche().multiply(BigDecimal.valueOf(noches));
    }

    private void validarTransicion(EstadoReserva estadoActual, EstadoReserva nuevoEstado) {
        if (estadoActual == nuevoEstado) {
            return;
        }
        Set<EstadoReserva> permitidos = switch (estadoActual) {
            case PRE_RESERVA -> Set.of(EstadoReserva.CONFIRMADA, EstadoReserva.CANCELADA);
            case CONFIRMADA -> Set.of(EstadoReserva.EN_ESTANCIA, EstadoReserva.CANCELADA);
            case EN_ESTANCIA -> Set.of(EstadoReserva.CHECK_OUT);
            case CHECK_OUT, CANCELADA -> Set.of();
        };
        if (!permitidos.contains(nuevoEstado)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Transición de estado no permitida"
            );
        }
    }

    private void actualizarEstadoHabitacion(Habitacion habitacion, EstadoReserva estadoReserva) {
        EstadoHabitacion estadoHabitacion = switch (estadoReserva) {
            case PRE_RESERVA, CONFIRMADA -> EstadoHabitacion.RESERVADA;
            case EN_ESTANCIA -> EstadoHabitacion.OCUPADA;
            case CHECK_OUT -> EstadoHabitacion.LIMPIEZA;
            case CANCELADA -> EstadoHabitacion.DISPONIBLE;
        };
        habitacion.setEstado(estadoHabitacion);
        habitacionRepository.save(habitacion);
    }
}
