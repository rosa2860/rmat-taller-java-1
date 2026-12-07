package mx.taller.catalogo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Contrato de {@link ProductoSuscripcion}: precio final = precio mensual × meses,
 * con 10 % de descuento si meses &gt;= 12.
 */
@DisplayName("ProductoSuscripcion (práctica guiada)")
class ProductoSuscripcionTest {

    private static ProductoSuscripcion suscripcion(String precioMensual, int meses) {
        return new ProductoSuscripcion("SUS-1", "Almacenamiento en la nube", new BigDecimal(precioMensual), meses);
    }

    private static void assertImporte(String esperado, BigDecimal real) {
        assertEquals(0, new BigDecimal(esperado).compareTo(real),
                () -> "Se esperaba " + esperado + " pero fue " + real);
    }

    @Test
    @DisplayName("no es Enviable")
    void noEsEnviable() {
        Producto producto = suscripcion("100", 6);

        assertFalse(producto instanceof Enviable);
    }

    @Test
    @DisplayName("1 mes: precio mensual sin descuento, 100")
    void unMes() {
        assertImporte("100", suscripcion("100", 1).precioFinal());
    }

    @Test
    @DisplayName("6 meses: 100 × 6 = 600, sin descuento")
    void seisMeses() {
        assertImporte("600", suscripcion("100", 6).precioFinal());
    }

    @Test
    @DisplayName("frontera: 11 meses no tiene descuento, 100 × 11 = 1100")
    void onceMesesSinDescuento() {
        assertImporte("1100", suscripcion("100", 11).precioFinal());
    }

    @Test
    @DisplayName("frontera: 12 meses ya tiene 10 % de descuento, 1200 × 0.90 = 1080")
    void doceMesesConDescuento() {
        assertImporte("1080", suscripcion("100", 12).precioFinal());
    }

    @Test
    @DisplayName("24 meses: 2400 × 0.90 = 2160")
    void veinticuatroMeses() {
        assertImporte("2160", suscripcion("100", 24).precioFinal());
    }

    @Test
    @DisplayName("polimorfismo: vista como Producto, aplica su propia regla")
    void precioFinalPolimorfico() {
        Producto producto = suscripcion("50", 12);

        assertImporte("540", producto.precioFinal());
    }

    @Test
    @DisplayName("rechaza 0 meses (ya provisto)")
    void rechazaCeroMeses() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> suscripcion("100", 0));
        assertEquals("Los meses deben ser al menos 1", error.getMessage());
    }
}
