
package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import static org.junit.jupiter.api.Assertions.*;

class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    void preparar() {
        cuenta = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("100.00")
        );
    }

    private void assertSaldo(String esperado) {
        assertEquals(
            0,
            new BigDecimal(esperado).compareTo(cuenta.getSaldo())
        );
    }

    @Test
    @DisplayName("Ciclo 1: una cuenta nueva guarda sus datos")
    void crearCuenta() {
        assertAll(
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Ana López", cuenta.getTitular()),
            () -> assertSaldo("100.00"),
            () -> assertNull(cuenta.getId())
        );
    }

    @Test
    @DisplayName("Ciclo 2: el titular es obligatorio")
    void titularInvalido() {
        assertAll(
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta(
                    "1000000000", "  ", BigDecimal.ZERO)
            ),
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta(
                    "1000000000", null, BigDecimal.ZERO)
            )
        );
    }

    @Test
    @DisplayName("Ciclo 3: el saldo inicial no puede ser negativo")
    void saldoInicialNegativo() {
        assertThrows(
            MontoInvalidoException.class,
            () -> new Cuenta(
                "1000000000",
                "Ana López",
                new BigDecimal("-1.00")
            )
        );
    }

    @Test
    @DisplayName("Ciclo 4: abonar aumenta el saldo")
    void abonarAumentaSaldo() {
        cuenta.abonar(new BigDecimal("50.00"));

        assertSaldo("150.00");
    }


}
