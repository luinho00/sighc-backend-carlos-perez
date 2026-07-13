package com.universidad.sighc.service;

import com.universidad.sighc.model.Producto;

import java.util.List;

public interface ProductoService {
    List<Producto> listarTodos();
    List<Producto> listarStockBajo();
    Producto obtenerPorId(Long id);
    Producto obtenerPorCodigoBarras(String codigoBarras);
    Producto guardar(Producto producto);
    Producto actualizar(Long id, Producto producto);
    Producto ajustarStock(Long id, Integer cantidad);
    void eliminar(Long id);
}
