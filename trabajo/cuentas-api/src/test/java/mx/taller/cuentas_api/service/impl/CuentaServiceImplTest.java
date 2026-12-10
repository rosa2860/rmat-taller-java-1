
package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaRepository;
import mx.taller.cuentas_api.service.NumeroCuentaService;

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private NumeroCuentaService numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    @Test
    @DisplayName("P1: abrir una cuenta genera número y guarda")
    void abrirCuenta() {

        when(numeroCuentaService.siguiente())
            .thenReturn("1000000000");

        when(cuentaRepository.save(any(Cuenta.class)))
            .thenAnswer(invocacion -> {
                Cuenta cuenta = invocacion.getArgument(0);
                cuenta.setId(1L);
                return cuenta;
            });

        Cuenta resultado = cuentaService.abrir(
            "Ana López",
            new BigDecimal("100.00")
        );

        assertAll(
            () -> assertEquals(1L, resultado.getId()),
            () -> assertEquals(
                "1000000000", resultado.getNumero()),
            () -> assertEquals(
                "Ana López", resultado.getTitular())
        );

        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P2: consultar devuelve una cuenta existente")
    void consultarCuentaExistente() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("100.00")
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        Cuenta resultado = cuentaService.consultar(1L);

        assertSame(cuenta, resultado);
    }
}
