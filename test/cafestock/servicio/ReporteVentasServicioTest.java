package cafestock.servicio;

import cafestock.modelo.Venta;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReporteVentasServicioTest {

    @Test
    void sumaVentasEntreFechaInicialYFinalIncluidas() {
        ReporteVentasServicio servicio = new ReporteVentasServicio();
        List<Venta> ventas = Arrays.asList(
                new Venta(1, LocalDate.of(2026, 12, 1), "CAF-01", 2, 3.00),
                new Venta(2, LocalDate.of(2026, 12, 3), "CAF-02", 2, 5.00),
                new Venta(3, LocalDate.of(2026, 12, 10), "COM-01", 1, 2.00)
        );

        double total = servicio.calcularTotalVentas(
                ventas,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 3)
        );

        assertEquals(8.00, total, 0.001);
    }
}