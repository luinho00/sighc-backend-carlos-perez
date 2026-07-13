package com.universidad.sighc.service;

import com.universidad.sighc.model.Huesped;

import java.util.List;

public interface HuespedService {
    List<Huesped> listarTodos();
    Huesped obtenerPorId(Long id);
    Huesped guardar(Huesped huesped);
    Huesped actualizar(Long id, Huesped huesped);
    void eliminar(Long id);
}
