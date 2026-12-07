package mx.taller.catalogo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Contrato de {@link Producto}. Como Producto es abstracta, las pruebas usan
 * {@link ProductoDigital}, cuyo constructor ya funciona.
 */
@DisplayName("Producto")
class ProductoTest {

    private static Producto digital(String sku, String nombre) {
        return new ProductoDigital(sku, nombre, new BigDecimal("100"), 10);
    }

    @Nested
    @DisplayName("Validación del constructor (ya provista: en verde desde el inicio)")
    class Validacion {

        @Test
        @DisplayName("rechaza un sku vacío")
        void rechazaSkuVacio() {
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                    () -> digital(" ", "Curso"));
            assertEquals("El sku es obligatorio", error.getMessage());
        }

        @Test
        @DisplayName("rechaza un nombre nulo")
        void rechazaNombreNulo() {
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                    () -> digital("DIG-1", null));
            assertEquals("El nombre es obligatorio", error.getMessage());
        }

        @Test
        @DisplayName("rechaza un precio base nulo")
        void rechazaPrecioNulo() {
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                    () -> new ProductoDigital("DIG-1", "Curso", null, 10));
            assertEquals("El precio base es obligatorio", error.getMessage());
        }

        @Test
        @DisplayName("rechaza un precio base negativo")
        void rechazaPrecioNegativo() {
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                    () -> new ProductoDigital("DIG-1", "Curso", new BigDecimal("-1"), 10));
            assertEquals("El precio base no puede ser negativo", error.getMessage());
        }
    }

    @Nested
    @DisplayName("equals, hashCode y toString (práctica guiada)")
    class Identidad {

        @Test
        @DisplayName("dos productos con el mismo sku son iguales aunque cambie el nombre")
        void mismoSkuSonIguales() {
            Producto a = digital("DIG-1", "Curso de Java");
            Producto b = digital("DIG-1", "Curso de Java, 2a edición");

            assertEquals(a, b);
        }

        @Test
        @DisplayName("dos productos con distinto sku no son iguales aunque tengan el mismo nombre")
        void distintoSkuNoSonIguales() {
            Producto a = digital("DIG-1", "Curso de Java");
            Producto b = digital("DIG-2", "Curso de Java");

            assertNotEquals(a, b);
        }

        @Test
        @DisplayName("un producto no es igual a null ni a un objeto de otro tipo")
        void noEsIgualANullNiAOtroTipo() {
            Producto a = digital("DIG-1", "Curso de Java");

            assertFalse(a.equals(null));
            assertFalse(a.equals("DIG-1"));
        }

        @Test
        @DisplayName("dos productos iguales tienen el mismo hashCode")
        void igualesTienenMismoHashCode() {
            Producto a = digital("DIG-1", "Curso de Java");
            Producto b = digital("DIG-1", "Otro nombre");

            assertEquals(a.hashCode(), b.hashCode());
        }

        @Test
        @DisplayName("toString incluye el sku y el nombre")
        void toStringIncluyeSkuYNombre() {
            String texto = digital("DIG-1", "Curso de Java").toString();

            assertTrue(texto.contains("DIG-1"), "toString debe incluir el sku: " + texto);
            assertTrue(texto.contains("Curso de Java"), "toString debe incluir el nombre: " + texto);
        }
    }
}
