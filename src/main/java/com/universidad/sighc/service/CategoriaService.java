package com.universidad.sighc.service;

import com.universidad.sighc.model.Categoria;

import java.util.List;

public interface CategoriaService {
    List<Categoria> listarTodos();
    Categoria obtenerPorId(Long id);
    Categoria guardar(Categoria categoria);
    Categoria actualizar(Long id, Categoria categoria);
    void eliminar(Long id);
}
