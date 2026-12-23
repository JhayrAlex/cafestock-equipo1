package cafestock.servicio;

import cafestock.modelo.Venta;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Pruebas TDD de HU-A5-CP3: ventana de los últimos 7 días incluido hoy. */
class CalculadoraReposicionVentanaTest {

    private static final LocalDate HOY = LocalDate.parse("2026-12-18");

    private final CalculadoraReposicion calculadora = new CalculadoraReposicion();

    private Venta venta(int numero, String fecha, String codigo, int cantidad) {
        return new Venta(numero, LocalDate.parse(fecha), codigo, cantidad, 0.0);
    }

    @Test
    void cuentaSoloLosUltimos7DiasIncluidoHoy() {
        List<Venta> ventas = List.of(
                venta(1, "2026-12-18", "CAF-01", 4),   // hoy: cuenta
                venta(2, "2026-12-12", "CAF-01", 3),   // primer día de la ventana: cuenta
                venta(3, "2026-12-11", "CAF-01", 50),  // 8 días atrás: no cuenta
                venta(4, "2026-12-19", "CAF-01", 20),  // fecha futura: no cuenta
                venta(5, "2026-12-15", "BEB-01", 9));  // otro producto: no cuenta

        assertEquals(7, calculadora.unidadesVendidasUltimos7Dias(ventas, "CAF-01", HOY));
    }
}