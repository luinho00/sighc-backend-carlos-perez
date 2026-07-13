package com.universidad.sighc.service;

import com.universidad.sighc.model.Proveedor;

import java.util.List;

public interface ProveedorService {
    List<Proveedor> listarTodos();
    Proveedor obtenerPorId(Long id);
    Proveedor guardar(Proveedor proveedor);
    Proveedor actualizar(Long id, Proveedor proveedor);
    void eliminar(Long id);
}
