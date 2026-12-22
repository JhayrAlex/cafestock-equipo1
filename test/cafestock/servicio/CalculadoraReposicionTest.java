package cafestock.servicio;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CalculadoraReposicionTest {
    @Test
    void rechazaDiasFueraDelRangoDe1a30() {
        CalculadoraReposicion calc = new CalculadoraReposicion();

        assertNotNull(calc.validarDias(0));
        assertNotNull(calc.validarDias(31));
        assertNull(calc.validarDias(1));
        assertNull(calc.validarDias(30));
    }
}
