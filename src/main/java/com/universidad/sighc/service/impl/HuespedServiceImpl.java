package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.Huesped;
import com.universidad.sighc.repository.HuespedRepository;
import com.universidad.sighc.service.HuespedService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class HuespedServiceImpl implements HuespedService {

    private final HuespedRepository huespedRepository;

    public HuespedServiceImpl(HuespedRepository huespedRepository) {
        this.huespedRepository = huespedRepository;
    }

    @Override
    public List<Huesped> listarTodos() {
        return huespedRepository.findAll();
    }

    @Override
    public Huesped obtenerPorId(Long id) {
        return huespedRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Huésped no encontrado"
                ));
    }

    @Override
    public Huesped guardar(Huesped huesped) {
        validarDocumentoUnico(huesped.getDocumento(), -1L);
        huesped.setHuespedId(null);
        return huespedRepository.save(huesped);
    }

    @Override
    public Huesped actualizar(Long id, Huesped huesped) {
        Huesped existente = obtenerPorId(id);
        validarDocumentoUnico(huesped.getDocumento(), id);
        existente.setNombre(huesped.getNombre());
        existente.setApellido(huesped.getApellido());
        existente.setDocumento(huesped.getDocumento());
        existente.setEmail(huesped.getEmail());
        existente.setTelefono(huesped.getTelefono());
        existente.setPreferencias(huesped.getPreferencias());
        return huespedRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        huespedRepository.delete(obtenerPorId(id));
    }

    private void validarDocumentoUnico(String documento, Long idExcluido) {
        if (huespedRepository.existsByDocumentoAndHuespedIdNot(documento, idExcluido)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un huésped con ese documento"
            );
        }
    }
}
