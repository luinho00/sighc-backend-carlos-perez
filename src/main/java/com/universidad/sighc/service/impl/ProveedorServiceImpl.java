package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.Proveedor;
import com.universidad.sighc.repository.ProveedorRepository;
import com.universidad.sighc.service.ProveedorService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public List<Proveedor> listarTodos() {
        return proveedorRepository.findAll();
    }

    @Override
    public Proveedor obtenerPorId(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Proveedor no encontrado"
                ));
    }

    @Override
    public Proveedor guardar(Proveedor proveedor) {
        validarIdentificacionUnica(proveedor.getIdentificacionFiscal(), -1L);
        proveedor.setProveedorId(null);
        return proveedorRepository.save(proveedor);
    }

    @Override
    public Proveedor actualizar(Long id, Proveedor proveedor) {
        Proveedor existente = obtenerPorId(id);
        validarIdentificacionUnica(proveedor.getIdentificacionFiscal(), id);
        existente.setRazonSocial(proveedor.getRazonSocial());
        existente.setIdentificacionFiscal(proveedor.getIdentificacionFiscal());
        existente.setEmail(proveedor.getEmail());
        existente.setTelefono(proveedor.getTelefono());
        existente.setDireccion(proveedor.getDireccion());
        return proveedorRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        proveedorRepository.delete(obtenerPorId(id));
    }

    private void validarIdentificacionUnica(String identificacion, Long idExcluido) {
        if (proveedorRepository.existsByIdentificacionFiscalAndProveedorIdNot(identificacion, idExcluido)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un proveedor con esa identificación fiscal"
            );
        }
    }
}
