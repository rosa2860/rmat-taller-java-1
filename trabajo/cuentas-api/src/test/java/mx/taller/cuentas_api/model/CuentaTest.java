
package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;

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

    @Test
    @DisplayName("Ciclo 5: rechaza abonos de cero o negativos")
    void abonarMontoInvalido() {
        assertAll(
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.abonar(BigDecimal.ZERO)
                );
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.abonar(new BigDecimal("-10.00"))
                );
                assertSaldo("100.00");
            }
        );
    }

    @Test
    @DisplayName("Ciclo 6: cargar disminuye el saldo")
    void cargarDisminuyeSaldo() {
        cuenta.cargar(new BigDecimal("30.00"));

        assertSaldo("70.00");
    }

    @Test
    @DisplayName("Ciclo 7: rechaza cargos de cero o negativos")
    void cargarMontoInvalido() {
        assertAll(
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.cargar(BigDecimal.ZERO)
                );
                assertSaldo("100.00");
            },
            () -> {
                assertThrows(
                    MontoInvalidoException.class,
                    () -> cuenta.cargar(new BigDecimal("-10.00"))
                );
                assertSaldo("100.00");
            }
        );
    }

    @Test
    @DisplayName("Ciclo 8: rechaza cargos superiores al saldo")
    void cargarSaldoInsuficiente() {
        assertThrows(
            SaldoInsuficienteException.class,
            () -> cuenta.cargar(new BigDecimal("100.01"))
        );

        assertSaldo("100.00");
    }


    @Test
    @DisplayName("Ciclo 9: una cuenta nueva nace activa")
    void cuentaNuevaActiva() {
        assertEquals(
            EstatusCuenta.ACTIVA,
            cuenta.getEstatus()
        );
    }

    @Test
    @DisplayName("Ciclo 10: bloquear cambia el estatus")
    void bloquearCuenta() {
        cuenta.bloquear();

        assertEquals(
            EstatusCuenta.BLOQUEADA,
            cuenta.getEstatus()
        );
    }

    @Test
    @DisplayName("Ciclo 11: desbloquear devuelve el estatus activo")
    void desbloquearCuenta() {
        cuenta.bloquear();

        cuenta.desbloquear();

        assertEquals(
            EstatusCuenta.ACTIVA,
            cuenta.getEstatus()
        );
    }

    @Test
    @DisplayName("Ciclo 12: una cuenta bloqueada no acepta abonos")
    void abonarCuentaBloqueada() {
        cuenta.bloquear();

        assertThrows(
            CuentaBloqueadaException.class,
            () -> cuenta.abonar(new BigDecimal("50.00"))
        );

        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 13: una cuenta bloqueada no acepta cargos")
    void cargarCuentaBloqueada() {
        cuenta.bloquear();

        assertThrows(
            CuentaBloqueadaException.class,
            () -> cuenta.cargar(new BigDecimal("30.00"))
        );

        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Frontera: cargar todo el saldo deja cero")
    void cargarTodoElSaldo() {
        cuenta.cargar(new BigDecimal("100.00"));

        assertSaldo("0.00");
    }

    @Test
    @DisplayName("Ciclo 14: actualizar el titular")
    void actualizarTitular() {

        cuenta.actualizarTitular("Ana María López");

        assertEquals(
            "Ana María López",
            cuenta.getTitular()
        );
    }

    @Test
    @DisplayName("Ciclo 15: rechaza titular vacío o nulo")
    void actualizarTitularInvalido() {

        String titularOriginal = cuenta.getTitular();

        assertAll(
            () -> {
                assertThrows(
                    DatoInvalidoException.class,
                    () -> cuenta.actualizarTitular("")
                );

                assertEquals(
                    titularOriginal,
                    cuenta.getTitular()
                );
            },
            () -> {
                assertThrows(
                    DatoInvalidoException.class,
                    () -> cuenta.actualizarTitular(null)
                );

                assertEquals(
                    titularOriginal,
                    cuenta.getTitular()
                );
            }
        );
    }

}
