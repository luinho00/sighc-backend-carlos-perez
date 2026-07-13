package com.universidad.sighc.service;

import com.universidad.sighc.model.Venta;

import java.util.List;

public interface VentaService {
    List<Venta> listarTodos();
    Venta obtenerPorId(Long id);
    Venta guardar(Venta venta);
    Venta actualizar(Long id, Venta venta);
    void eliminar(Long id);
}
