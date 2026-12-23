package cafestock.servicio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Pruebas TDD de HU-A5-CP4: redondeo hacia arriba (Math.ceil) de la sugerencia. */
class CalculadoraReposicionRedondeoTest {

    private final CalculadoraReposicion calculadora = new CalculadoraReposicion();

    @Test
    void redondeaHaciaArribaCuandoHayDecimales() {
        // 10 / 7 * 3 = 4.28 -> 5
        assertEquals(5, calculadora.unidadesAPedir(10, 3, 0));
        // 15 / 7 * 3 - 2 = 4.43 -> 5
        assertEquals(5, calculadora.unidadesAPedir(15, 3, 2));
    }

    @Test
    void noSumaUnidadesCuandoElResultadoEsExacto() {
        // 14 / 7 * 3 = 6.0 -> 6
        assertEquals(6, calculadora.unidadesAPedir(14, 3, 0));
    }
}
