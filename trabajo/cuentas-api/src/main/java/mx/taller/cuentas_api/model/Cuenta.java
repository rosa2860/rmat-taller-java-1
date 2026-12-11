
package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import mx.taller.cuentas_api.util.MontoUtil;

@Entity
@Table(name = "cuentas")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;

    private String titular;

    @Column(precision = 15, scale = 2)
    private BigDecimal saldo;

    @Enumerated(EnumType.STRING)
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
