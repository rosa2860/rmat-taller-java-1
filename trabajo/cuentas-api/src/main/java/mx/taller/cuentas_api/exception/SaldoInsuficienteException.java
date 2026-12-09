package mx.taller.cuentas_api.exception;

public class SaldoInsuficienteException
        extends ReglaNegocioException {

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}