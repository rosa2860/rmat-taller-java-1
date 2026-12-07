package mx.taller.hola;
import org.apache.commons.lang3.StringUtils;
/**
 * Arma el mensaje de bienvenida al taller.
 *
 * <p>Es la clase más sencilla posible: sirve para practicar el ciclo de vida de Maven
 * (compilar, probar y empaquetar) sin distraerse con la lógica.
 */
public class Saludo {

    /**
     * Devuelve el saludo de bienvenida para una persona.
     *
     * <p>Ejemplo: {@code saludar("Ana")} devuelve {@code "Hola, Ana. Bienvenida al taller."}
     *
     * @param nombre nombre de la persona, tal como se recibe
     * @return el saludo con el nombre
     */
    public String saludar(String nombre) {
        return "Hola, "+ StringUtils.capitalize(nombre.strip())+". Bienvenida al taller.";
        // return "Hola, " + nombre + ". Bienvenida al taller.";
    }
}
