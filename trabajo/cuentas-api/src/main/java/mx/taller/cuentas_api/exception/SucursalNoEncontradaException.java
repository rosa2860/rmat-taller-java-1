package mx.taller.cuentas_api.exception;

public class SucursalNoEncontradaException
        extends RecursoNoEncontradoException {

    public SucursalNoEncontradaException(Long id) {

        super("No existe la sucursal con id " + id);
    }
}
