
package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.exception.CuentaConSaldoException;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaRepository;
import mx.taller.cuentas_api.service.NumeroCuentaService;

//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;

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

    @Test
    @DisplayName("P3: consultar una cuenta inexistente lanza excepción")
    void consultarCuentaInexistente() {

        when(cuentaRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertThrows(
            CuentaNoEncontradaException.class,
            () -> cuentaService.consultar(99L)
        );
    }

    @Test
    @DisplayName("P4: listar devuelve las cuentas del repositorio")
    void listarCuentas() {

        Cuenta cuenta1 = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("100.00")
        );

        Cuenta cuenta2 = new Cuenta(
            "1000000001",
            "Juan Pérez",
            new BigDecimal("200.00")
        );

        cuenta1.setId(1L);
        cuenta2.setId(2L);

        when(cuentaRepository.findAll())
            .thenReturn(List.of(cuenta1, cuenta2));

        List<Cuenta> resultado = cuentaService.listar();

        assertEquals(2, resultado.size());
    }

    @Test
    @DisplayName("P5: actualizar cuenta inexistente no guarda")
    void actualizarCuentaInexistente() {

        when(cuentaRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertThrows(
            CuentaNoEncontradaException.class,
            () -> cuentaService.actualizarTitular(
                99L, "Ana María López")
        );

        verify(cuentaRepository, never())
            .save(any(Cuenta.class));
    }

    @Test
    @DisplayName("P6: actualizar titular modifica y guarda la cuenta")
    void actualizarTitularExistente() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("100.00")
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        when(cuentaRepository.save(cuenta))
            .thenReturn(cuenta);

        Cuenta resultado = cuentaService.actualizarTitular(
            1L,
            "Ana María López"
        );

        assertEquals(
            "Ana María López",
            resultado.getTitular()
        );

        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P7: cerrar cuenta inexistente no elimina")
    void cerrarCuentaInexistente() {

        when(cuentaRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertThrows(
            CuentaNoEncontradaException.class,
            () -> cuentaService.cerrar(99L)
        );

        verify(cuentaRepository, never())
            .deleteById(anyLong());
    }

    @Test
    @DisplayName("P8: cerrar cuenta con saldo cero elimina")
    void cerrarCuentaSinSaldo() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("0.00")
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        cuentaService.cerrar(1L);

        verify(cuentaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("P9: no se puede cerrar una cuenta con saldo")
    void cerrarCuentaConSaldo() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("100.00")
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        assertThrows(
            CuentaConSaldoException.class,
            () -> cuentaService.cerrar(1L)
        );

        verify(cuentaRepository, never())
            .deleteById(anyLong());
    }

    @Test
    @DisplayName("P10: la falla del repositorio se propaga")
    void fallaDelRepositorio() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Ana López",
            BigDecimal.ZERO
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        doThrow(new IllegalStateException(
            "Error al eliminar la cuenta"))
            .when(cuentaRepository)
            .deleteById(1L);

        assertThrows(
            IllegalStateException.class,
            () -> cuentaService.cerrar(1L)
        );

        verify(cuentaRepository).deleteById(1L);
    }
}
