
package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.util.MontoUtil;

@Getter
public class Cuenta {

    private Long id;
    private String numero;
    private String titular;
    private BigDecimal saldo;
    private EstatusCuenta estatus;

public Cuenta(String numero, String titular,
              BigDecimal saldoInicial) {

    validarTitular(titular);

    if (saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
        throw new MontoInvalidoException(
            "El saldo inicial no puede ser negativo"
        );
    }

    this.numero = numero;
    this.titular = titular;
    this.saldo = saldoInicial;
    this.estatus = EstatusCuenta.ACTIVA;
}

    private void validarTitular(String titular) {

        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException(
                "El titular es obligatorio"
            );
        }
    }
    public void setId(Long id) {
        this.id = id;
    }

    public void abonar(BigDecimal monto) {

        validarCuentaActiva();

        MontoUtil.validarPositivo(monto);

        saldo = saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {

        validarCuentaActiva();

        MontoUtil.validarPositivo(monto);

        if (monto.compareTo(saldo) > 0) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente"
            );
        }

        saldo = saldo.subtract(monto);
    }

    public void bloquear() {
        estatus = EstatusCuenta.BLOQUEADA;
    }

     public void desbloquear() {
        estatus = EstatusCuenta.ACTIVA;
    }

    private void validarCuentaActiva() {

        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException(
                "La cuenta está bloqueada"
            );
        }
    }

    public void actualizarTitular(String titular) {

        validarTitular(titular);

        this.titular = titular;
    }

}
