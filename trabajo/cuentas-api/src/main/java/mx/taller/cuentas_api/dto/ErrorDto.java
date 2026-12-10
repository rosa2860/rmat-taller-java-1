package mx.taller.cuentas_api.dto;

import lombok.Getter;

/**
 * Material base del módulo 7: el cuerpo uniforme de toda respuesta de error.
 * Ejemplo: { "codigo": "CUENTA_CON_SALDO", "mensaje": "No se puede cerrar la cuenta ..." }
 */
@Getter
public class ErrorDto {

    private final String codigo;
    private final String mensaje;

    public ErrorDto(String codigo, String mensaje) {
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    /**
     * Deriva el código del nombre de la excepción, sin "Exception" y en mayúsculas
     * separadas por guion bajo: SaldoInsuficienteException → SALDO_INSUFICIENTE.
     */
    public static String codigoDe(Exception ex) {
        return ex.getClass().getSimpleName()
                .replace("Exception", "")
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .toUpperCase();
    }
}
