package com.universidad.sighc.service;

import com.universidad.sighc.model.DetalleVenta;

import java.util.List;

public interface DetalleVentaService {
    List<DetalleVenta> listarTodos();
    List<DetalleVenta> listarPorVenta(Long ventaId);
    DetalleVenta obtenerPorId(Long id);
    DetalleVenta guardar(DetalleVenta detalleVenta);
    DetalleVenta actualizar(Long id, DetalleVenta detalleVenta);
    void eliminar(Long id);
}
