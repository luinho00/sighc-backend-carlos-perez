package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.Caja;
import com.universidad.sighc.model.EstadoCaja;
import com.universidad.sighc.model.EstadoComprobante;
import com.universidad.sighc.repository.CajaRepository;
import com.universidad.sighc.repository.VentaRepository;
import com.universidad.sighc.service.CajaService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CajaServiceImpl implements CajaService {

    private final CajaRepository cajaRepository;
    private final VentaRepository ventaRepository;

    public CajaServiceImpl(CajaRepository cajaRepository, VentaRepository ventaRepository) {
        this.cajaRepository = cajaRepository;
        this.ventaRepository = ventaRepository;
    }

    @Override
    public List<Caja> listarTodos() {
        return cajaRepository.findAll();
    }

    @Override
    public Caja obtenerPorId(Long id) {
        return cajaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Caja no encontrada"
                ));
    }

    @Override
    public Caja abrir(Caja caja) {
        if (caja.getUsuarioId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar el usuario");
        }
        if (cajaRepository.existsByUsuarioIdAndEstado(caja.getUsuarioId(), EstadoCaja.ABIERTA)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El usuario ya tiene una caja abierta");
        }
        caja.setCajaId(null);
        caja.setFechaApertura(LocalDateTime.now());
        caja.setFechaCierre(null);
        caja.setEstado(EstadoCaja.ABIERTA);
        caja.setMontoEsperado(null);
        caja.setMontoContado(null);
        caja.setDiferencia(null);
        return cajaRepository.save(caja);
    }

    @Override
    @Transactional
    public Caja cerrar(Long id, BigDecimal montoContado) {
        Caja caja = obtenerPorId(id);
        if (caja.getEstado() != EstadoCaja.ABIERTA) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La caja ya está cerrada");
        }
        if (montoContado == null || montoContado.signum() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El monto contado no puede ser negativo");
        }
        LocalDateTime cierre = LocalDateTime.now();
        BigDecimal ventas = ventaRepository.sumarVentasPeriodo(
                caja.getFechaApertura(),
                cierre,
                EstadoComprobante.ANULADO,
                caja.getUsuarioId()
        );
        BigDecimal esperado = caja.getMontoInicial().add(ventas);
        caja.setFechaCierre(cierre);
        caja.setMontoEsperado(esperado);
        caja.setMontoContado(montoContado);
        caja.setDiferencia(montoContado.subtract(esperado));
        caja.setEstado(EstadoCaja.CERRADA);
        return cajaRepository.save(caja);
    }

    @Override
    public void eliminar(Long id) {
        Caja caja = obtenerPorId(id);
        if (caja.getEstado() == EstadoCaja.ABIERTA) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No se puede eliminar una caja abierta");
        }
        cajaRepository.delete(caja);
    }
}
