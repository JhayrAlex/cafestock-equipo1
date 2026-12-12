package cafestock.servicio;

import cafestock.modelo.Venta;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ReporteVentasServicioTest {

    @Test
    void sumaVentasEntreFechaInicialYFinalIncluidas() {
        ReporteVentasServicio servicio = new ReporteVentasServicio();
        List<Venta> ventas = Arrays.asList(
                new Venta(1, LocalDate.of(2026, 12, 1), "CAF-01", 2, 3.00),
                new Venta(2, LocalDate.of(2026, 12, 3), "CAF-02", 2, 5.00),
                new Venta(3, LocalDate.of(2026, 12, 10), "COM-01", 1, 2.00));

        double total = servicio.calcularTotalVentas(
                ventas,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 3));

        assertEquals(8.00, total, 0.001);
    }

    @Test
    void rechazaFechaInicialPosteriorALaFinal() {
        ReporteVentasServicio servicio = new ReporteVentasServicio();

        String mensaje = servicio.validarRangoFechas(
                LocalDate.of(2026, 12, 10),
                LocalDate.of(2026, 12, 1));
        assertNotNull(mensaje);

        // fechas iguales sí son un rango válido
        assertNull(servicio.validarRangoFechas(
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 1)));
    }

    @Test
    void totalCeroYMensajeCuandoNoHayVentasEnElPeriodo() {
        ReporteVentasServicio servicio = new ReporteVentasServicio();
        List<Venta> ventas = Arrays.asList(
                new Venta(1, LocalDate.of(2026, 12, 1), "CAF-01", 2, 3.00),
                new Venta(2, LocalDate.of(2026, 12, 3), "CAF-02", 2, 5.00)
        );

        LocalDate inicio = LocalDate.of(2026, 12, 15);
        LocalDate fin = LocalDate.of(2026, 12, 20);

        assertEquals(0.00, servicio.calcularTotalVentas(ventas, inicio, fin), 0.001);
        assertEquals("No hay ventas en ese período", servicio.obtenerMensajeSinVentas(ventas, inicio, fin));
    }
}