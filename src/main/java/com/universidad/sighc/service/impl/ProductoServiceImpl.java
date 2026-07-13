package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.Producto;
import com.universidad.sighc.model.Categoria;
import com.universidad.sighc.model.Proveedor;
import com.universidad.sighc.repository.CategoriaRepository;
import com.universidad.sighc.repository.ProductoRepository;
import com.universidad.sighc.repository.ProveedorRepository;
import com.universidad.sighc.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProveedorRepository proveedorRepository;

    public ProductoServiceImpl(
            ProductoRepository productoRepository,
            CategoriaRepository categoriaRepository,
            ProveedorRepository proveedorRepository
    ) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Override
    public List<Producto> listarStockBajo() {
        return productoRepository.findProductosConStockBajo();
    }

    @Override
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Producto no encontrado"
                ));
    }

    @Override
    public Producto obtenerPorCodigoBarras(String codigoBarras) {
        return productoRepository.findByCodigoBarras(codigoBarras)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Producto no encontrado"
                ));
    }

    @Override
    public Producto guardar(Producto producto) {
        validarProducto(producto, -1L);
        producto.setProductoId(null);
        asignarRelaciones(producto);
        return productoRepository.save(producto);
    }

    @Override
    public Producto actualizar(Long id, Producto producto) {
        Producto existente = obtenerPorId(id);
        validarProducto(producto, id);
        asignarRelaciones(producto);
        existente.setNombreProducto(producto.getNombreProducto());
        existente.setCodigoBarras(producto.getCodigoBarras());
        existente.setPrecio(producto.getPrecio());
        existente.setCosto(producto.getCosto());
        existente.setStockActual(producto.getStockActual());
        existente.setStockMinimo(producto.getStockMinimo());
        existente.setFechaCaducidad(producto.getFechaCaducidad());
        existente.setCategoria(producto.getCategoria());
        existente.setProveedor(producto.getProveedor());
        return productoRepository.save(existente);
    }

    @Override
    public Producto ajustarStock(Long id, Integer cantidad) {
        if (cantidad == null || cantidad == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad no puede ser cero");
        }
        Producto producto = obtenerPorId(id);
        int nuevoStock = producto.getStockActual() + cantidad;
        if (nuevoStock < 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El stock no puede ser negativo");
        }
        producto.setStockActual(nuevoStock);
        return productoRepository.save(producto);
    }

    @Override
    public void eliminar(Long id) {
        productoRepository.delete(obtenerPorId(id));
    }

    private void validarProducto(Producto producto, Long idExcluido) {
        if (productoRepository.existsByCodigoBarrasAndProductoIdNot(
                producto.getCodigoBarras(),
                idExcluido
        )) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un producto con ese código de barras"
            );
        }
        if (producto.getCosto() != null && producto.getPrecio().compareTo(producto.getCosto()) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El precio de venta no puede ser menor que el costo"
            );
        }
    }

    private void asignarRelaciones(Producto producto) {
        if (producto.getCategoria() == null || producto.getCategoria().getCategoriaId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar la categoría");
        }
        Categoria categoria = categoriaRepository.findById(producto.getCategoria().getCategoriaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Categoría no encontrada"
                ));
        producto.setCategoria(categoria);

        if (producto.getProveedor() != null && producto.getProveedor().getProveedorId() != null) {
            Proveedor proveedor = proveedorRepository.findById(producto.getProveedor().getProveedorId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Proveedor no encontrado"
                    ));
            producto.setProveedor(proveedor);
        } else {
            producto.setProveedor(null);
        }
    }
}
