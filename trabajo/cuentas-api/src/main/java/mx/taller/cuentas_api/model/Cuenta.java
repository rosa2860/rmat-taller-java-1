
package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas_api.exception.DatoInvalidoException;

@Getter
public class Cuenta {

    private Long id;
    private String numero;
    private String titular;
    private BigDecimal saldo;

    public Cuenta(String numero, String titular,
                BigDecimal saldoInicial) {

        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException(
                "El titular es obligatorio"
            );
        }

        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
