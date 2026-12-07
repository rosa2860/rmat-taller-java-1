package mx.taller.catalogo;

import java.math.BigDecimal;

/**
 * Producto que se entrega físicamente, por lo que tiene peso y costo de envío.
 *
 * <p>Reglas:
 * <ul>
 *   <li><b>Costo de envío</b> = {@link #COSTO_BASE_ENVIO} (50) + {@link #COSTO_POR_KG} (10) × {@code pesoKg}.
 *       Ejemplo: 5 kg cuestan 50 + 10 × 5 = 100 de envío.</li>
 *   <li><b>Precio final</b> = precio base + costo de envío.
 *       Ejemplo: precio base 3000 y 5 kg dan 3000 + 100 = 3100.</li>
 * </ul>
 *
 * <p>El precio final incluye el costo de envío.
 */
public class ProductoFisico extends Producto implements Enviable {

    /** Parte fija del costo de envío, sin importar el peso. */
    public static final BigDecimal COSTO_BASE_ENVIO = new BigDecimal("50");

    /** Costo de envío por cada kilogramo de peso. */
    public static final BigDecimal COSTO_POR_KG = new BigDecimal("10");

    private final BigDecimal pesoKg;

    /**
     * @param pesoKg peso en kilogramos; no puede ser nulo ni negativo
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public ProductoFisico(String sku, String nombre, BigDecimal precioBase, BigDecimal pesoKg) {
        super(sku, nombre, precioBase);
        if (pesoKg == null) {
            throw new IllegalArgumentException("El peso es obligatorio");
        }
        if (pesoKg.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El peso no puede ser negativo");
        }
        this.pesoKg = pesoKg;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    /**
     * Costo de envío = 50 + 10 × pesoKg.
     */
    @Override
    public BigDecimal costoEnvio() {
        return COSTO_BASE_ENVIO.add(COSTO_POR_KG.multiply(pesoKg));
    }

    /**
     * Precio final = precio base + costo de envío.
     */
    @Override
    public BigDecimal precioFinal() {
        return getPrecioBase().add(costoEnvio());
    }
}
