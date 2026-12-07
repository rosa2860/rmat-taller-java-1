
package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl servicio;

    @BeforeEach
    void preparar() {
        servicio = new NumeroCuentaServiceImpl();
    }

    @Test
    void generaNumeroDeDiezDigitos() {
        String numero = servicio.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void generaNumerosDistintosYConsecutivos() {
        String primero = servicio.siguiente();
        String segundo = servicio.siguiente();

        assertNotEquals(primero, segundo);

        assertEquals(
            Long.parseLong(primero) + 1,
            Long.parseLong(segundo)
        );
    }
}
