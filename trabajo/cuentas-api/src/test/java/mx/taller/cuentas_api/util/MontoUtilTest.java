
package mx.taller.cuentas_api.util;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;

import static org.junit.jupiter.api.Assertions.*;

class MontoUtilTest {

    @Test
    @DisplayName("Un monto positivo es válido")
    void montoPositivo() {
        assertDoesNotThrow(
            () -> MontoUtil.validarPositivo(
                new BigDecimal("50.00"))
        );
    }

    @Test
    @DisplayName("Cero, negativo y nulo son inválidos")
    void montosInvalidos() {
        assertAll(
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(BigDecimal.ZERO)
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(
                    new BigDecimal("-1.00"))
            ),
            () -> assertThrows(
                MontoInvalidoException.class,
                () -> MontoUtil.validarPositivo(null)
            )
        );
    }

    @Test
    @DisplayName("Monto inválido también es un dato inválido")
    void jerarquiaDeExcepciones() {
        DatoInvalidoException error = assertThrows(
            DatoInvalidoException.class,
            () -> MontoUtil.validarPositivo(BigDecimal.ZERO)
        );

        assertInstanceOf(MontoInvalidoException.class, error);
    }
}
