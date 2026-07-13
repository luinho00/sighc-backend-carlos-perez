package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.DetalleVenta;
import com.universidad.sighc.model.Producto;
import com.universidad.sighc.model.Venta;
import com.universidad.sighc.repository.DetalleVentaRepository;
import com.universidad.sighc.repository.ProductoRepository;
import com.universidad.sighc.repository.VentaRepository;
import com.universidad.sighc.service.DetalleVentaService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {

    private final DetalleVentaRepository detalleVentaRepository;
    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;

    public DetalleVentaServiceImpl(
            DetalleVentaRepository detalleVentaRepository,
            VentaRepository ventaRepository,
            ProductoRepository productoRepository
    ) {
        this.detalleVentaRepository = detalleVentaRepository;
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<DetalleVenta> listarTodos() {
        return detalleVentaRepository.findAll();
    }

    @Override
    public List<DetalleVenta> listarPorVenta(Long ventaId) {
        return detalleVentaRepository.findByVentaVentaId(ventaId);
    }

    @Override
    public DetalleVenta obtenerPorId(Long id) {
        return detalleVentaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Detalle de venta no encontrado"
                ));
    }

    @Override
    @Transactional
    public DetalleVenta guardar(DetalleVenta detalleVenta) {
        Venta venta = obtenerVenta(detalleVenta);
        Producto producto = obtenerProducto(detalleVenta);
        validarCantidadYStock(detalleVenta.getCantidad(), producto, 0);
        detalleVenta.setDetalleVentaId(null);
        prepararDetalle(detalleVenta, venta, producto);
        producto.setStockActual(producto.getStockActual() - detalleVenta.getCantidad());
        productoRepository.save(producto);
        DetalleVenta guardado = detalleVentaRepository.save(detalleVenta);
        recalcularVenta(venta);
        return guardado;
    }

    @Override
    @Transactional
    public DetalleVenta actualizar(Long id, DetalleVenta detalleVenta) {
        DetalleVenta existente = obtenerPorId(id);
        Producto productoAnterior = existente.getProducto();
        productoAnterior.setStockActual(productoAnterior.getStockActual() + existente.getCantidad());
        productoRepository.save(productoAnterior);

        Venta venta = obtenerVenta(detalleVenta);
        Producto producto = obtenerProducto(detalleVenta);
        validarCantidadYStock(detalleVenta.getCantidad(), producto, 0);
        existente.setCantidad(detalleVenta.getCantidad());
        prepararDetalle(existente, venta, producto);
        producto.setStockActual(producto.getStockActual() - existente.getCantidad());
        productoRepository.save(producto);
        DetalleVenta guardado = detalleVentaRepository.save(existente);
        recalcularVenta(venta);
        return guardado;
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        DetalleVenta detalle = obtenerPorId(id);
        Venta venta = detalle.getVenta();
        Producto producto = detalle.getProducto();
        producto.setStockActual(producto.getStockActual() + detalle.getCantidad());
        productoRepository.save(producto);
        detalleVentaRepository.delete(detalle);
        detalleVentaRepository.flush();
        recalcularVenta(venta);
    }

    private Venta obtenerVenta(DetalleVenta detalleVenta) {
        if (detalleVenta.getVenta() == null || detalleVenta.getVenta().getVentaId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar la venta");
        }
        return ventaRepository.findById(detalleVenta.getVenta().getVentaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Venta no encontrada"));
    }

    private Producto obtenerProducto(DetalleVenta detalleVenta) {
        if (detalleVenta.getProducto() == null || detalleVenta.getProducto().getProductoId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar el producto");
        }
        return productoRepository.findById(detalleVenta.getProducto().getProductoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    private void validarCantidadYStock(Integer cantidad, Producto producto, int stockAdicional) {
        if (cantidad == null || cantidad < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor que cero");
        }
        if (producto.getStockActual() + stockAdicional < cantidad) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuficiente");
        }
    }

    private void prepararDetalle(DetalleVenta detalle, Venta venta, Producto producto) {
        detalle.setVenta(venta);
        detalle.setProducto(producto);
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setSubtotal(producto.getPrecio().multiply(BigDecimal.valueOf(detalle.getCantidad())));
    }

    private void recalcularVenta(Venta venta) {
        BigDecimal subtotal = detalleVentaRepository.findByVentaVentaId(venta.getVentaId()).stream()
                .map(DetalleVenta::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        venta.setSubtotal(subtotal);
        venta.setTotal(subtotal.subtract(venta.getDescuento()).add(venta.getImpuestos()));
        ventaRepository.save(venta);
    }
}
