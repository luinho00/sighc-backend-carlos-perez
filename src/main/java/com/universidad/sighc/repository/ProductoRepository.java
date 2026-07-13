package com.universidad.sighc.repository;

import com.universidad.sighc.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByCodigoBarras(String codigoBarras);

    boolean existsByCodigoBarrasAndProductoIdNot(String codigoBarras, Long productoId);

    @Query("select p from Producto p where p.stockActual <= p.stockMinimo order by p.stockActual asc")
    List<Producto> findProductosConStockBajo();
}
