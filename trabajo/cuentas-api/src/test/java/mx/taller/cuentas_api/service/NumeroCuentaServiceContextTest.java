
package mx.taller.cuentas_api.service;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import mx.taller.cuentas_api.service.impl.NumeroCuentaServiceImpl;

@SpringBootTest
class NumeroCuentaServiceContextTest {

    private final NumeroCuentaService servicio;

    @Autowired
    NumeroCuentaServiceContextTest(NumeroCuentaService servicio) {
        this.servicio = servicio;
    }

    @Test
    void elBeanExisteYEsLaImplementacionCorrecta() {
        assertNotNull(servicio);

        assertInstanceOf(NumeroCuentaServiceImpl.class, servicio);
    }

    @Test
    void elBeanGeneraNumeroDeDiezDigitos() {
        String numero = servicio.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }
}
