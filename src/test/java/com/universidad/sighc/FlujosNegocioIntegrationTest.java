package com.universidad.sighc;

import com.universidad.sighc.model.Categoria;
import com.universidad.sighc.model.DetalleVenta;
import com.universidad.sighc.model.EstadoHabitacion;
import com.universidad.sighc.model.Habitacion;
import com.universidad.sighc.model.Huesped;
import com.universidad.sighc.model.MetodoPago;
import com.universidad.sighc.model.Producto;
import com.universidad.sighc.model.Reserva;
import com.universidad.sighc.model.Venta;
import com.universidad.sighc.repository.ProductoRepository;
import com.universidad.sighc.service.CategoriaService;
import com.universidad.sighc.service.HabitacionService;
import com.universidad.sighc.service.HuespedService;
import com.universidad.sighc.service.ProductoService;
import com.universidad.sighc.service.ReservaService;
import com.universidad.sighc.service.VentaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class FlujosNegocioIntegrationTest {

    @Autowired
    private HabitacionService habitacionService;

    @Autowired
    private HuespedService huespedService;

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private VentaService ventaService;

    @Autowired
    private ProductoRepository productoRepository;

    @Test
    void impideReservasSolapadasParaLaMismaHabitacion() {
        Habitacion habitacion = crearHabitacion("101");
        Huesped huesped = crearHuesped("0102030405");

        Reserva primera = crearReserva(habitacion, huesped, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 5));
        reservaService.guardar(primera);

        Reserva solapada = crearReserva(habitacion, huesped, LocalDate.of(2026, 8, 4), LocalDate.of(2026, 8, 7));
        assertThrows(ResponseStatusException.class, () -> reservaService.guardar(solapada));
    }

    @Test
    void registraVentaCalculaTotalYDescuentaStock() {
        Categoria categoria = new Categoria();
        categoria.setNombreCategoria("Bebidas");
        categoria = categoriaService.guardar(categoria);

        Producto producto = new Producto();
        producto.setNombreProducto("Agua mineral");
        producto.setCodigoBarras("786000000001");
        producto.setCosto(new BigDecimal("0.50"));
        producto.setPrecio(new BigDecimal("1.25"));
        producto.setStockActual(10);
        producto.setStockMinimo(2);
        producto.setCategoria(categoria);
        producto = productoService.guardar(producto);

        DetalleVenta detalle = new DetalleVenta();
        detalle.setProducto(producto);
        detalle.setCantidad(3);

        Venta venta = new Venta();
        venta.setUsuarioId(1L);
        venta.setMetodoPago(MetodoPago.EFECTIVO);
        venta.setDetalles(List.of(detalle));

        Venta guardada = ventaService.guardar(venta);

        assertEquals(new BigDecimal("3.75"), guardada.getTotal());
        assertEquals(7, productoRepository.findById(producto.getProductoId()).orElseThrow().getStockActual());
    }

    private Habitacion crearHabitacion(String numero) {
        Habitacion habitacion = new Habitacion();
        habitacion.setNumHabitacion(numero);
        habitacion.setTipo("DOBLE");
        habitacion.setEstado(EstadoHabitacion.DISPONIBLE);
        habitacion.setTarifaNoche(new BigDecimal("45.00"));
        habitacion.setCapacidad(2);
        return habitacionService.guardar(habitacion);
    }

    private Huesped crearHuesped(String documento) {
        Huesped huesped = new Huesped();
        huesped.setNombre("Carlos");
        huesped.setApellido("Pérez");
        huesped.setDocumento(documento);
        huesped.setEmail("carlos@example.com");
        return huespedService.guardar(huesped);
    }

    private Reserva crearReserva(
            Habitacion habitacion,
            Huesped huesped,
            LocalDate inicio,
            LocalDate fin
    ) {
        Reserva reserva = new Reserva();
        reserva.setHabitacion(habitacion);
        reserva.setHuesped(huesped);
        reserva.setFechaInicio(inicio);
        reserva.setFechaFin(fin);
        return reserva;
    }
}
