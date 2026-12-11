package mx.taller.cuentas_api.service.impl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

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

}
