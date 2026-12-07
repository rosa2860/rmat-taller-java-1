package mx.taller.catalogo;

import java.math.BigDecimal;

/**
 * Capacidad de un producto que se envía a domicilio. Solo los productos que se
 * entregan físicamente la implementan; un producto digital o una suscripción no.
 */
public interface Enviable {

    /**
     * @return lo que cuesta enviar el producto
     */
    BigDecimal costoEnvio();
}
