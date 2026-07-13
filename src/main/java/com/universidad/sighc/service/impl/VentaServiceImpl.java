package com.universidad.sighc.service.impl;

import com.universidad.sighc.model.DetalleVenta;
import com.universidad.sighc.model.EstadoComprobante;
import com.universidad.sighc.model.Producto;
import com.universidad.sighc.model.Venta;
import com.universidad.sighc.repository.ProductoRepository;
import com.universidad.sighc.repository.VentaRepository;
import com.universidad.sighc.service.VentaService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;

    public VentaServiceImpl(
            VentaRepository ventaRepository,
            ProductoRepository productoRepository
    ) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Venta> listarTodos() {
        return ventaRepository.findAll();
    }

    @Override
    public Venta obtenerPorId(Long id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Venta no encontrada"
                ));
    }

    @Override
    @Transactional
    public Venta guardar(Venta venta) {
        validarCabecera(venta);
        venta.setVentaId(null);
        prepararCabecera(venta);
        List<DetalleVenta> detalles = procesarDetalles(venta, venta.getDetalles());
        venta.setDetalles(detalles);
        calcularTotales(venta);
        return ventaRepository.save(venta);
    }

    @Override
    @Transactional
    public Venta actualizar(Long id, Venta venta) {
        Venta existente = obtenerPorId(id);
        validarCabecera(venta);
        restaurarStock(existente.getDetalles());

        List<DetalleVenta> solicitados = new ArrayList<>(venta.getDetalles());
        existente.getDetalles().clear();
        existente.setMetodoPago(venta.getMetodoPago());
        existente.setDescuento(valorSeguro(venta.getDescuento()));
        existente.setImpuestos(valorSeguro(venta.getImpuestos()));
        existente.setEstado(venta.getEstado() == null ? existente.getEstado() : venta.getEstado());
        existente.setUsuarioId(venta.getUsuarioId());
        existente.getDetalles().addAll(procesarDetalles(existente, solicitados));
        calcularTotales(existente);
        return ventaRepository.save(existente);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Venta venta = obtenerPorId(id);
        restaurarStock(venta.getDetalles());
        ventaRepository.delete(venta);
    }

    private void validarCabecera(Venta venta) {
        if (venta.getUsuarioId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar el usuario");
        }
        if (venta.getMetodoPago() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar el método de pago");
        }
        if (venta.getDetalles() == null || venta.getDetalles().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La venta debe contener productos");
        }
    }

    private void prepararCabecera(Venta venta) {
        venta.setNumeroComprobante("VEN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        venta.setFechaEmision(LocalDateTime.now());
        venta.setEstado(venta.getEstado() == null ? EstadoComprobante.PAGADO : venta.getEstado());
        venta.setDescuento(valorSeguro(venta.getDescuento()));
        venta.setImpuestos(valorSeguro(venta.getImpuestos()));
    }

    private List<DetalleVenta> procesarDetalles(Venta venta, List<DetalleVenta> solicitados) {
        List<DetalleVenta> procesados = new ArrayList<>();
        for (DetalleVenta solicitado : solicitados) {
            if (solicitado.getProducto() == null || solicitado.getProducto().getProductoId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar el producto");
            }
            if (solicitado.getCantidad() == null || solicitado.getCantidad() < 1) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor que cero");
            }
            Producto producto = productoRepository.findById(solicitado.getProducto().getProductoId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Producto no encontrado"
                    ));
            if (producto.getStockActual() < solicitado.getCantidad()) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Stock insuficiente para " + producto.getNombreProducto()
                );
            }
            producto.setStockActual(producto.getStockActual() - solicitado.getCantidad());
            productoRepository.save(producto);

            DetalleVenta detalle = new DetalleVenta();
            detalle.setCantidad(solicitado.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalle.setSubtotal(producto.getPrecio().multiply(BigDecimal.valueOf(solicitado.getCantidad())));
            detalle.setProducto(producto);
            detalle.setVenta(venta);
            procesados.add(detalle);
        }
        return procesados;
    }

    private void calcularTotales(Venta venta) {
        BigDecimal subtotal = venta.getDetalles().stream()
                .map(DetalleVenta::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal total = subtotal
                .subtract(valorSeguro(venta.getDescuento()))
                .add(valorSeguro(venta.getImpuestos()));
        if (total.signum() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El total de la venta no puede ser negativo");
        }
        venta.setSubtotal(subtotal);
        venta.setTotal(total);
    }

    private void restaurarStock(List<DetalleVenta> detalles) {
        for (DetalleVenta detalle : detalles) {
            Producto producto = detalle.getProducto();
            producto.setStockActual(producto.getStockActual() + detalle.getCantidad());
            productoRepository.save(producto);
        }
    }

    private BigDecimal valorSeguro(BigDecimal valor) {
        return valor == null ? BigDecimal.ZERO : valor;
    }
}
