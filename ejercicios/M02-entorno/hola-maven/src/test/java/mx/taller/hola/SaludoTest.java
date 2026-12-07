package mx.taller.hola;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Pruebas de {@link Saludo}. Maven las ejecuta en la fase {@code test}.
 */
class SaludoTest {

    private final Saludo saludo = new Saludo();

    @Test
    void saludarIncluyeElNombre() {
        assertEquals("Hola, Ana. Bienvenida al taller.", saludo.saludar("Ana"));
    }

    @Test
    void saludarRespetaElNombreCompleto() {
        assertEquals("Hola, María López. Bienvenida al taller.", saludo.saludar("María López"));
    }

    @Test
    void saludarNormalizaElNombre() {
        assertEquals("Hola, Rosa. Bienvenida al taller.", saludo.saludar("  rosa   "));
    }
}
