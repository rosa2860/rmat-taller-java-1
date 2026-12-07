package mx.taller.catalogo;

import java.math.BigDecimal;

/**
 * Producto del catálogo. Es la clase base de la jerarquía: no se puede instanciar
 * directamente, solo a través de sus subclases ({@link ProductoFisico},
 * {@link ProductoDigital} y {@link ProductoSuscripcion}).
 *
 * <p>Cada subclase decide cómo se calcula su precio final sobrescribiendo
 * {@link #precioFinal()}.
 *
 * <p>Esta clase se entrega completa, salvo por {@code equals}, {@code hashCode} y
 * {@code toString}: esos tres métodos los escribes tú en la práctica guiada.
 */
public abstract class Producto {

    private final String sku;
    private final String nombre;
    private final BigDecimal precioBase;

    /**
     * Crea un producto validando sus datos obligatorios.
     *
     * @param sku        clave única del producto; no puede ser nula ni estar vacía
     * @param nombre     nombre del producto; no puede ser nulo ni estar vacío
     * @param precioBase precio base; no puede ser nulo ni negativo
     * @throws IllegalArgumentException si algún dato no es válido
     */
    protected Producto(String sku, String nombre, BigDecimal precioBase) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("El sku es obligatorio");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (precioBase == null) {
            throw new IllegalArgumentException("El precio base es obligatorio");
        }
        if (precioBase.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        this.sku = sku;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public String getSku() {
        return sku;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecioBase() {
        return precioBase;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Producto)) {
            return false;
        }
        Producto producto = (Producto) o;
        return sku.equals(producto.sku);
    }

    @Override
    public int hashCode() {
        return sku.hashCode();
    }

    @Override
    public String toString() {
        return "Producto{sku='" + sku + "', nombre='" + nombre + "'}";
    }

    /**
     * Precio que se cobra por el producto. Cada subclase define su propia regla.
     *
     * @return el precio final del producto
     */
    public abstract BigDecimal precioFinal();
}
