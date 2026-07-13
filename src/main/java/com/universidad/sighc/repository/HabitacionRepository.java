package com.universidad.sighc.repository;

import com.universidad.sighc.model.Habitacion;
import com.universidad.sighc.model.EstadoHabitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {
    List<Habitacion> findByEstado(EstadoHabitacion estado);

    boolean existsByNumHabitacionIgnoreCaseAndHabitacionIdNot(String numero, Long habitacionId);
}
