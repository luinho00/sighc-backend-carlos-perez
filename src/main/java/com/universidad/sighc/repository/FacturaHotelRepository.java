package com.universidad.sighc.repository;

import com.universidad.sighc.model.FacturaHotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacturaHotelRepository extends JpaRepository<FacturaHotel, Long> {
    boolean existsByReservaReservaId(Long reservaId);

    boolean existsByReservaReservaIdAndFacturaHotelIdNot(Long reservaId, Long facturaHotelId);
}
