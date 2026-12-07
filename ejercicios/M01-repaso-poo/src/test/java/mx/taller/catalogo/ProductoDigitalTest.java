package mx.taller.catalogo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Contrato de {@link ProductoDigital}: precio final = precio base.
 */
@DisplayName("ProductoDigital (demo)")
class ProductoDigitalTest {

    private static ProductoDigital digital(String precioBase) {
        return new ProductoDigital("DIG-1", "Curso de Java", new BigDecimal(precioBase), 2048);
    }

    private static void assertImporte(String esperado, BigDecimal real) {
        assertEquals(0, new BigDecimal(esperado).compareTo(real),
                () -> "Se esperaba " + esperado + " pero fue " + real);
    }

    @Test
    @DisplayName("no es Enviable")
    void noEsEnviable() {
        Producto producto = digital("800");

        assertFalse(producto instanceof Enviable);
    }

    @Test
    @DisplayName("precio final = precio base: 800")
    void precioFinalIgualAlBase() {
        assertImporte("800", digital("800").precioFinal());
    }

    @Test
    @DisplayName("un producto gratuito tiene precio final 0")
    void productoGratuito() {
        assertImporte("0", digital("0").precioFinal());
    }

    @Test
    @DisplayName("polimorfismo: vista como Producto, cobra el precio base")
    void precioFinalPolimorfico() {
        Producto producto = digital("300");

        assertImporte("300", producto.precioFinal());
    }

    @Test
    @DisplayName("rechaza un tamaño de 0 MB (ya provisto)")
    void rechazaTamanoCero() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new ProductoDigital("DIG-1", "Curso", new BigDecimal("800"), 0));
        assertEquals("El tamaño en MB debe ser mayor que cero", error.getMessage());
    }
}
