package mx.taller.catalogo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Contrato de {@link ProductoFisico}: costo de envío = 50 + 10 × pesoKg;
 * precio final = precio base + costo de envío.
 */
@DisplayName("ProductoFisico (demo)")
class ProductoFisicoTest {

    private static ProductoFisico fisico(String precioBase, String pesoKg) {
        return new ProductoFisico("FIS-1", "Monitor", new BigDecimal(precioBase), new BigDecimal(pesoKg));
    }

    /** Compara importes por valor: 100 y 100.00 son el mismo importe. */
    private static void assertImporte(String esperado, BigDecimal real) {
        assertEquals(0, new BigDecimal(esperado).compareTo(real),
                () -> "Se esperaba " + esperado + " pero fue " + real);
    }

    @Test
    @DisplayName("es Enviable")
    void esEnviable() {
        Producto producto = fisico("3000", "5");

        assertTrue(producto instanceof Enviable);
    }

    @Test
    @DisplayName("costo de envío con 5 kg: 50 + 10 × 5 = 100")
    void costoEnvioCincoKilos() {
        assertImporte("100", fisico("3000", "5").costoEnvio());
    }

    @Test
    @DisplayName("costo de envío con 0 kg: solo la parte fija, 50")
    void costoEnvioSinPeso() {
        assertImporte("50", fisico("3000", "0").costoEnvio());
    }

    @Test
    @DisplayName("costo de envío con peso decimal, 2.5 kg: 50 + 25 = 75")
    void costoEnvioPesoDecimal() {
        assertImporte("75", fisico("3000", "2.5").costoEnvio());
    }

    @Test
    @DisplayName("precio final = precio base + costo de envío: 3000 + 100 = 3100")
    void precioFinalSumaEnvio() {
        assertImporte("3100", fisico("3000", "5").precioFinal());
    }

    @Test
    @DisplayName("polimorfismo: vista como Producto, también suma el envío")
    void precioFinalPolimorfico() {
        Producto producto = fisico("400", "1");

        assertImporte("460", producto.precioFinal());
    }

    @Test
    @DisplayName("rechaza un peso negativo (ya provisto)")
    void rechazaPesoNegativo() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> fisico("3000", "-1"));
        assertEquals("El peso no puede ser negativo", error.getMessage());
    }
}
