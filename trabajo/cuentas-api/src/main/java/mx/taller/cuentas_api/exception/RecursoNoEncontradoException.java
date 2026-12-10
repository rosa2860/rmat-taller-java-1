
package mx.taller.cuentas_api.exception;

public class RecursoNoEncontradoException
        extends ReglaNegocioException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
