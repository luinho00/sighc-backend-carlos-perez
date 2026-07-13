package com.universidad.sighc.service;

import com.universidad.sighc.model.Caja;

import java.math.BigDecimal;
import java.util.List;

public interface CajaService {
    List<Caja> listarTodos();
    Caja obtenerPorId(Long id);
    Caja abrir(Caja caja);
    Caja cerrar(Long id, BigDecimal montoContado);
    void eliminar(Long id);
}
