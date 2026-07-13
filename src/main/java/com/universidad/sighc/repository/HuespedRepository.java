package com.universidad.sighc.repository;

import com.universidad.sighc.model.Huesped;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HuespedRepository extends JpaRepository<Huesped, Long> {
    boolean existsByDocumentoAndHuespedIdNot(String documento, Long huespedId);
}
