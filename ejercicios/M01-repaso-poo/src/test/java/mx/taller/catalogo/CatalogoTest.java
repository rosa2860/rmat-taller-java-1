package mx.taller.catalogo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Contrato de {@link Catalogo} (kata de Streams). Usa los 8 productos de
 * {@link DatosCatalogo}; sus precios finales están en el Javadoc de esa clase.
 */
@DisplayName("Catalogo (práctica autónoma)")
class CatalogoTest {

    private final Catalogo catalogo = new Catalogo(DatosCatalogo.productos());
    private final Catalogo vacio = new Catalogo(List.of());

    private static void assertImporte(String esperado, BigDecimal real) {
        assertEquals(0, new BigDecimal(esperado).compareTo(real),
                () -> "Se esperaba " + esperado + " pero fue " + real);
    }

    private static List<String> skus(List<Producto> productos) {
        return productos.stream().map(Producto::getSku).toList();
    }

    @Nested
    @DisplayName("totalInventario()")
    class TotalInventario {

        @Test
        @DisplayName("suma los precios finales: 460 + 3100 + 2700 + 800 + 300 + 150 + 600 + 540 = 8650")
        void sumaPreciosFinales() {
            assertImporte("8650", catalogo.totalInventario());
        }

        @Test
        @DisplayName("con el catálogo vacío regresa 0")
        void totalConCatalogoVacio() {
            assertImporte("0", vacio.totalInventario());
        }
    }

    @Nested
    @DisplayName("nombresEnviables()")
    class NombresEnviables {

        @Test
        @DisplayName("regresa solo los nombres de los productos físicos, en orden")
        void soloFisicos() {
            assertEquals(List.of("Teclado", "Monitor", "Silla ergonómica"), catalogo.nombresEnviables());
        }

        @Test
        @DisplayName("con el catálogo vacío regresa una lista vacía")
        void nombresConCatalogoVacio() {
            assertTrue(vacio.nombresEnviables().isEmpty());
        }
    }

    @Nested
    @DisplayName("masCarosQue(limite)")
    class MasCarosQue {

        @Test
        @DisplayName("límite 500: compara el precio final, no el base (el Antivirus cuesta 50 al mes pero 540 en total)")
        void limiteQuinientos() {
            List<Producto> resultado = catalogo.masCarosQue(new BigDecimal("500"));

            assertEquals(List.of("FIS-002", "FIS-003", "DIG-001", "SUS-001", "SUS-002"), skus(resultado));
        }

        @Test
        @DisplayName("límite 600: el que cuesta exactamente 600 no se incluye (estrictamente mayor)")
        void limiteExactoNoSeIncluye() {
            List<Producto> resultado = catalogo.masCarosQue(new BigDecimal("600"));

            assertEquals(List.of("FIS-002", "FIS-003", "DIG-001"), skus(resultado));
        }

        @Test
        @DisplayName("límite 5000: ningún producto lo supera, regresa una lista vacía")
        void ningunoSuperaElLimite() {
            assertTrue(catalogo.masCarosQue(new BigDecimal("5000")).isEmpty());
        }
    }
}
