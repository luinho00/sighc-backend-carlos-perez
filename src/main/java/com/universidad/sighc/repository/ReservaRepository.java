package com.universidad.sighc.repository;

import com.universidad.sighc.model.EstadoReserva;
import com.universidad.sighc.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByHuespedHuespedId(Long huespedId);

    boolean existsByHabitacionHabitacionIdAndEstadoNotInAndFechaInicioLessThanAndFechaFinGreaterThan(
            Long habitacionId,
            Collection<EstadoReserva> estadosExcluidos,
            LocalDate fechaFin,
            LocalDate fechaInicio
    );

    boolean existsByHabitacionHabitacionIdAndReservaIdNotAndEstadoNotInAndFechaInicioLessThanAndFechaFinGreaterThan(
            Long habitacionId,
            Long reservaId,
            Collection<EstadoReserva> estadosExcluidos,
            LocalDate fechaFin,
            LocalDate fechaInicio
    );
}
