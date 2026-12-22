package cafestock.servicio;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraReposicionTest {
    @Test
    void rechazaDiasFueraDelRangoDe1a30() {
        CalculadoraReposicion calc = new CalculadoraReposicion();

        assertNotNull(calc.validarDias(0));
        assertNotNull(calc.validarDias(31));
        assertNull(calc.validarDias(1));
        assertNull(calc.validarDias(30));
    }

    @Test
    void sugiereSegunElPromedioDeSieteDias() {
        CalculadoraReposicion calc = new CalculadoraReposicion();
        // 14 vendidas en 7 días (2 por día), faltan 5 días, stock 4: 2 × 5 − 4 = 6
        assertEquals(6, calc.unidadesAPedir(14, 5, 4));
    }
}
