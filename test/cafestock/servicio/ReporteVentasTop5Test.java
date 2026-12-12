package cafestock.servicio;

import cafestock.modelo.Venta;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Pruebas TDD de HU-A4: Top 5 de productos más vendidos (CP2 y CP3). */
class ReporteVentasTop5Test {

    private static final Map<String, String> NOMBRES = Map.of(
            "CAF-01", "Cafe",
            "POS-01", "Brownie",
            "BEB-01", "Jugo",
            "COM-01", "Empanada",
            "POS-02", "Galletas",
            "COM-02", "Sanduche");

    private static final LocalDate INICIO = LocalDate.parse("2026-12-01");
    private static final LocalDate FIN = LocalDate.parse("2026-12-10");

    private final ReporteVentasServicio servicio = new ReporteVentasServicio();

    private Venta venta(int numero, String fecha, String codigo, int cantidad) {
        return new Venta(numero, LocalDate.parse(fecha), codigo, cantidad, 0.0);
    }

    @Test
    void ordenaTop5PorUnidadesVendidasYDesempataPorNombre() {
        List<Venta> ventas = List.of(
                venta(1, "2026-12-01", "CAF-01", 10),
                venta(2, "2026-12-02", "POS-01", 10),
                venta(3, "2026-12-03", "BEB-01", 5),
                venta(4, "2026-12-04", "COM-01", 7),
                venta(5, "2026-12-05", "POS-02", 6),
                venta(6, "2026-12-06", "COM-02", 3),
                venta(7, "2026-12-07", "BEB-01", 3),
                venta(8, "2026-11-30", "COM-02", 50));

        Map<String, Integer> top = servicio.top5(ventas, NOMBRES, INICIO, FIN);

        assertEquals(List.of("Brownie", "Cafe", "Jugo", "Empanada", "Galletas"),
                new ArrayList<>(top.keySet()));
        assertEquals(8, top.get("Jugo"));
    }

    @Test
    void muestraSoloLosProductosVendidosCuandoSonMenosDeCinco() {
        List<Venta> ventas = List.of(
                venta(1, "2026-12-01", "BEB-01", 4),
                venta(2, "2026-12-02", "CAF-01", 9),
                venta(3, "2026-12-03", "POS-01", 4));

        Map<String, Integer> top = servicio.top5(ventas, NOMBRES, INICIO, FIN);

        assertEquals(List.of("Cafe", "Brownie", "Jugo"), new ArrayList<>(top.keySet()));
    }
}