package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.Categoria;
import com.universidad.sighc.repository.CategoriaRepository;
import com.universidad.sighc.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Categoria> listarTodos() {
        return categoriaRepository.findAll();
    }

    @Override
    public Categoria obtenerPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Categoría no encontrada"
                ));
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        validarNombreUnico(categoria.getNombreCategoria(), -1L);
        categoria.setCategoriaId(null);
        return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria actualizar(Long id, Categoria categoria) {
        Categoria existente = obtenerPorId(id);
        validarNombreUnico(categoria.getNombreCategoria(), id);
        existente.setNombreCategoria(categoria.getNombreCategoria());
        existente.setDescripcion(categoria.getDescripcion());
        return categoriaRepository.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        categoriaRepository.delete(obtenerPorId(id));
    }

    private void validarNombreUnico(String nombre, Long idExcluido) {
        if (categoriaRepository.existsByNombreCategoriaIgnoreCaseAndCategoriaIdNot(nombre, idExcluido)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe una categoría con ese nombre"
            );
        }
    }
}
