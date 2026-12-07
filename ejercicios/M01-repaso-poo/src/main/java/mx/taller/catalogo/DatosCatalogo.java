package mx.taller.catalogo;

import java.math.BigDecimal;
import java.util.List;

/**
 * Datos de ejemplo para el catálogo: 8 productos de los tres tipos, con valores redondos
 * para que puedas comprobar los resultados a mano.
 *
 * <pre>
 * SKU      Tipo         Nombre                        Datos             Precio final
 * FIS-001  Físico       Teclado                       400, 1 kg         400 + 60  =  460
 * FIS-002  Físico       Monitor                       3000, 5 kg        3000 + 100 = 3100
 * FIS-003  Físico       Silla ergonómica              2500, 15 kg       2500 + 200 = 2700
 * DIG-001  Digital      Curso de Java                 800, 2048 MB                   800
 * DIG-002  Digital      Libro electrónico de SQL      300, 15 MB                     300
 * DIG-003  Digital      Plantillas de presentación    150, 50 MB                     150
 * SUS-001  Suscripción  Almacenamiento en la nube     100/mes, 6 meses  100 × 6  =   600
 * SUS-002  Suscripción  Antivirus                     50/mes, 12 meses  600 × 0.90 = 540
 * </pre>
 */
public final class DatosCatalogo {

    private DatosCatalogo() {
        // Solo métodos estáticos
    }

    /**
     * @return una lista nueva con los 8 productos de ejemplo
     */
    public static List<Producto> productos() {
        return List.of(
                new ProductoFisico("FIS-001", "Teclado", new BigDecimal("400"), new BigDecimal("1")),
                new ProductoFisico("FIS-002", "Monitor", new BigDecimal("3000"), new BigDecimal("5")),
                new ProductoFisico("FIS-003", "Silla ergonómica", new BigDecimal("2500"), new BigDecimal("15")),
                new ProductoDigital("DIG-001", "Curso de Java", new BigDecimal("800"), 2048),
                new ProductoDigital("DIG-002", "Libro electrónico de SQL", new BigDecimal("300"), 15),
                new ProductoDigital("DIG-003", "Plantillas de presentación", new BigDecimal("150"), 50),
                new ProductoSuscripcion("SUS-001", "Almacenamiento en la nube", new BigDecimal("100"), 6),
                new ProductoSuscripcion("SUS-002", "Antivirus", new BigDecimal("50"), 12));
    }
}
