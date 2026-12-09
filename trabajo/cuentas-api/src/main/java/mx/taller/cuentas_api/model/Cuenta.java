
package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;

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

    if (saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
        throw new MontoInvalidoException(
            "El saldo inicial no puede ser negativo"
        );
    }

    this.numero = numero;
    this.titular = titular;
    this.saldo = saldoInicial;
}

    public void setId(Long id) {
        this.id = id;
    }

    public void abonar(BigDecimal monto) {

        if (monto == null ||
            monto.compareTo(BigDecimal.ZERO) <= 0) {

            throw new MontoInvalidoException(
                "El monto debe ser mayor que cero"
            );
        }

        saldo = saldo.add(monto);
    }


    public void cargar(BigDecimal monto) {

        if (monto == null ||
            monto.compareTo(BigDecimal.ZERO) <= 0) {

            throw new MontoInvalidoException(
                "El monto debe ser mayor que cero"
            );
        }

        saldo = saldo.subtract(monto);
    }
}
