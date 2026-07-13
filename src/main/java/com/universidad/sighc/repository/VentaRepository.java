package com.universidad.sighc.repository;

import com.universidad.sighc.model.EstadoComprobante;
import com.universidad.sighc.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    @Query("select coalesce(sum(v.total), 0) from Venta v " +
            "where v.fechaEmision between :inicio and :fin " +
            "and v.estado <> :estadoExcluido and v.usuarioId = :usuarioId")
    BigDecimal sumarVentasPeriodo(
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin,
            @Param("estadoExcluido") EstadoComprobante estadoExcluido,
            @Param("usuarioId") Long usuarioId
    );
}
