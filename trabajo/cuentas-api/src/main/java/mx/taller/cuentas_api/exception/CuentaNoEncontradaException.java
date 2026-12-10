package mx.taller.cuentas_api.exception;

public class CuentaNoEncontradaException
        extends RecursoNoEncontradoException {

    public CuentaNoEncontradaException(Long id) {
        super("No existe la cuenta con id " + id);
    }
}
