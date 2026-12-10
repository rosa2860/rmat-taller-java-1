
package mx.taller.cuentas_api.exception;

public class CuentaConSaldoException
        extends ReglaNegocioException {

    public CuentaConSaldoException(String mensaje) {
        super(mensaje);
    }
}
