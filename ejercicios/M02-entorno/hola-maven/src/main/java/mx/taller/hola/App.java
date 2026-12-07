package mx.taller.hola;

/**
 * Punto de entrada del programa: imprime en la consola el saludo de {@link Saludo}.
 *
 * <p>Uso, después de {@code mvn package}:
 * <pre>
 * java -cp target/hola-maven-1.0.0.jar mx.taller.hola.App Ana
 * </pre>
 * Si no se pasa ningún nombre, saluda a {@code "mundo"}.
 */
public class App {

    public static void main(String[] args) {
        String nombre = args.length > 0 ? args[0] : "mundo";
        System.out.println(new Saludo().saludar(nombre));
    }
}
