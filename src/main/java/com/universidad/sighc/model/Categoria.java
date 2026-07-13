package com.universidad.sighc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoriaId;
    @NotBlank
    @Column(nullable = false, unique = true, length = 80)
    private String nombreCategoria;
    @Column(length = 250)
    private String descripcion;

    public Long getCategoriaId() {
        return this.categoriaId;
    }

    public String getNombreCategoria() {
        return this.nombreCategoria;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setCategoriaId(final Long categoriaId) {
        this.categoriaId = categoriaId;
    }

    public void setNombreCategoria(final String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public Categoria() {
    }
}
