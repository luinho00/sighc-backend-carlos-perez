package com.universidad.sighc.repository;

import com.universidad.sighc.model.Caja;
import com.universidad.sighc.model.EstadoCaja;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CajaRepository extends JpaRepository<Caja, Long> {
    boolean existsByUsuarioIdAndEstado(Long usuarioId, EstadoCaja estado);
}
