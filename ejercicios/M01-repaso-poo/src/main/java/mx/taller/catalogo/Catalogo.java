package mx.taller.catalogo;

import java.math.BigDecimal;
import java.util.List;

/**
 * Catálogo de productos. Se consulta con Streams (kata de la práctica autónoma).
 *
 * <p>Las tres consultas trabajan con el <b>precio final</b> de cada producto
 * ({@link Producto#precioFinal()}), no con el precio base, y respetan el orden
 * en que los productos vienen en la lista.
 */
public class Catalogo {

    private final List<Producto> productos;

    /**
     * @param productos productos del catálogo; no puede ser nula (sí puede estar vacía)
     * @throws IllegalArgumentException si la lista es nula
     */
    public Catalogo(List<Producto> productos) {
        if (productos == null) {
            throw new IllegalArgumentException("La lista de productos es obligatoria");
        }
        this.productos = List.copyOf(productos);
    }

    /**
     * @return los productos del catálogo (lista de solo lectura)
     */
    public List<Producto> getProductos() {
        return productos;
    }

    /**
     * Suma del precio final de todos los productos. Con el catálogo vacío regresa cero.
     * Pista: {@code map} + {@code reduce}.
     *
     * @return el valor total del inventario
     */
    public BigDecimal totalInventario() {
        return productos.stream()
                .map(Producto::precioFinal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Nombres de los productos que se pueden enviar (los que implementan {@link Enviable}),
     * en el orden del catálogo.
     * Pista: {@code filter} + {@code map} + {@code collect} (o {@code toList()}).
     *
     * @return los nombres de los productos enviables
     */
    public List<String> nombresEnviables() {
        return productos.stream()
                .filter(p -> p instanceof Enviable)
                .map(Producto::getNombre)
                .toList();
        //throw new UnsupportedOperationException("Por implementar en la práctica autónoma");
    }

    /**
     * Productos cuyo precio final es <b>estrictamente mayor</b> que el límite, en el orden
     * del catálogo. Un producto que cuesta exactamente el límite no se incluye.
     * Pista: {@code filter} + {@code collect} (o {@code toList()}).
     *
     * @param limite precio de referencia
     * @return los productos más caros que el límite
     */
    public List<Producto> masCarosQue(BigDecimal limite) {
        return productos.stream()
               .filter(p -> p.precioFinal().compareTo(limite) > 0)
               .toList();
        //throw new UnsupportedOperationException("Por implementar en la práctica autónoma");
    }
}
