package com.universidad.sighc.service;

import com.universidad.sighc.model.FacturaHotel;

import java.util.List;

public interface FacturaHotelService {
    List<FacturaHotel> listarTodos();
    FacturaHotel obtenerPorId(Long id);
    FacturaHotel guardar(FacturaHotel facturaHotel);
    FacturaHotel actualizar(Long id, FacturaHotel facturaHotel);
    void eliminar(Long id);
}
