package cafestock.servicio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class VerificacionJUnitTest {

    @Test
    void junitEjecutaCorrectamenteConElProyecto() {
        assertNull(ValidadorProducto.validarDatosProducto("CAF-99", "Prueba", "1.50", "10", "2"));
        assertNotNull(ValidadorProducto.validarDatosProducto("", "Prueba", "1.50", "10", "2"));
    }
}