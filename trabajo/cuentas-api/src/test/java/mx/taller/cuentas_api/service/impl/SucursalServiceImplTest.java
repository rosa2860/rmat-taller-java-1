package mx.taller.cuentas_api.service.impl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas_api.exception.ClaveDuplicadaException;
import mx.taller.cuentas_api.exception.SucursalNoEncontradaException;
import mx.taller.cuentas_api.model.Sucursal;
import mx.taller.cuentas_api.repository.SucursalRepository;

@ExtendWith(MockitoExtension.class)
class SucursalServiceImplTest {

    @Mock
    private SucursalRepository sucursalRepository;

    @InjectMocks
    private SucursalServiceImpl sucursalService;


    @Test
    @DisplayName("P1: crear una sucursal correctamente")
    void crearSucursalCorrectamente() {

        Sucursal guardada = new Sucursal(
            "SUC-001",
            "Sucursal Centro",
            "Ciudad de México"
        );

        guardada.setId(1L);

        when(sucursalRepository.findByClave("SUC-001"))
            .thenReturn(Optional.empty());

        when(sucursalRepository.save(any(Sucursal.class)))
            .thenReturn(guardada);

        Sucursal resultado = sucursalService.crear(
            "SUC-001",
            "Sucursal Centro",
            "Ciudad de México"
        );

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("SUC-001", resultado.getClave());
        assertEquals("Sucursal Centro", resultado.getNombre());
        assertEquals("Ciudad de México", resultado.getCiudad());

        verify(sucursalRepository).findByClave("SUC-001");
        verify(sucursalRepository).save(any(Sucursal.class));
    }


    @Test
    @DisplayName("P2: rechazar una clave duplicada")
    void rechazarClaveDuplicada() {

        Sucursal existente = new Sucursal(
            "SUC-001",
            "Sucursal Centro",
            "Ciudad de México"
        );

        existente.setId(1L);

        when(sucursalRepository.findByClave("SUC-001"))
            .thenReturn(Optional.of(existente));

        assertThrows(
            ClaveDuplicadaException.class,
            () -> sucursalService.crear(
                "SUC-001",
                "Sucursal Norte",
                "Monterrey"
            )
        );

        verify(sucursalRepository).findByClave("SUC-001");

        verify(sucursalRepository, never())
            .save(any(Sucursal.class));
    }


    @Test
    @DisplayName("P3: buscar una sucursal por ID existente")
    void buscarSucursalPorIdCorrectamente() {

        Sucursal sucursal = new Sucursal(
            "SUC-001",
            "Sucursal Centro",
            "Ciudad de México"
        );

        sucursal.setId(1L);

        when(sucursalRepository.findById(1L))
            .thenReturn(Optional.of(sucursal));

        Sucursal resultado =
            sucursalService.buscarPorId(1L);

        assertSame(sucursal, resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("SUC-001", resultado.getClave());

        verify(sucursalRepository).findById(1L);
    }


    @Test
    @DisplayName("P4: buscar una sucursal inexistente")
    void buscarSucursalNoEncontrada() {

        when(sucursalRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertThrows(
            SucursalNoEncontradaException.class,
            () -> sucursalService.buscarPorId(99L)
        );

        verify(sucursalRepository).findById(99L);
    }
}
