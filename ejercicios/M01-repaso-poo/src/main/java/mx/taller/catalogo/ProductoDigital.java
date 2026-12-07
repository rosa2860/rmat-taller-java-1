package mx.taller.catalogo;

import java.math.BigDecimal;

/**
 * Producto que se descarga (un curso, un libro electrónico, unas plantillas).
 * No se envía, así que <b>no</b> implementa {@link Enviable}.
 *
 * <p>Regla: <b>precio final</b> = precio base (no hay cargos extra).
 * Ejemplo: precio base 800 da precio final 800.
 *
 * <p>El precio final corresponde al precio base.
 */
public class ProductoDigital extends Producto {

    private final int tamanoMb;

    /**
     * @param tamanoMb tamaño de la descarga en megabytes; debe ser mayor que cero
     * @throws IllegalArgumentException si algún dato no es válido
     */
    public ProductoDigital(String sku, String nombre, BigDecimal precioBase, int tamanoMb) {
        super(sku, nombre, precioBase);
        if (tamanoMb <= 0) {
            throw new IllegalArgumentException("El tamaño en MB debe ser mayor que cero");
        }
        this.tamanoMb = tamanoMb;
    }

    public int getTamanoMb() {
        return tamanoMb;
    }

    /**
     * Precio final = precio base.
     */
    @Override
    public BigDecimal precioFinal() {
        return getPrecioBase();
    }

}
