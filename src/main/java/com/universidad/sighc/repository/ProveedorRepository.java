package com.universidad.sighc.repository;

import com.universidad.sighc.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    boolean existsByIdentificacionFiscalAndProveedorIdNot(String identificacionFiscal, Long proveedorId);
}
