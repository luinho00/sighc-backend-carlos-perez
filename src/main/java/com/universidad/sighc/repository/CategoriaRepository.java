package com.universidad.sighc.repository;

import com.universidad.sighc.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNombreCategoriaIgnoreCaseAndCategoriaIdNot(String nombre, Long categoriaId);
}
