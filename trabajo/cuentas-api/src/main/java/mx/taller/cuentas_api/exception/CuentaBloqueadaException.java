package mx.taller.cuentas_api.exception;

public class CuentaBloqueadaException
        extends ReglaNegocioException {

    public CuentaBloqueadaException(String mensaje) {
        super(mensaje);
    }
}