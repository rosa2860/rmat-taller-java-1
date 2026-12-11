
package mx.taller.cuentas_api.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.dao.DataIntegrityViolationException;

import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.model.Cuenta;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager em;

    @Autowired
    CuentaRepositoryTest(
            CuentaRepository cuentaRepository,
            TestEntityManager em) {

        this.cuentaRepository = cuentaRepository;
        this.em = em;
    }

    @Test
    @DisplayName("P1: guardar una cuenta genera un ID")
    void guardarCuentaGeneraId() {

        Cuenta cuenta = new Cuenta(
            "1000000001",
            "Ana López",
            new BigDecimal("100.00")
        );

        assertNull(cuenta.getId());

        Cuenta guardada = cuentaRepository.save(cuenta);

        assertNotNull(guardada.getId());
    }

    @Test
    @DisplayName("P2: buscar por ID recupera los datos de la cuenta")
    void buscarCuentaPorId() {

        Cuenta cuenta = new Cuenta(
            "1000000002",
            "Bea Ruiz",
            new BigDecimal("50.00")
        );

        Cuenta guardada = cuentaRepository.save(cuenta);

        Long id = guardada.getId();

        em.flush();
        em.clear();

        Cuenta recuperada = cuentaRepository.findById(id)
            .orElseThrow();

        assertEquals(id, recuperada.getId());

        assertEquals("1000000002", recuperada.getNumero());

        assertEquals("Bea Ruiz", recuperada.getTitular());

        assertEquals(
            0,
            new BigDecimal("50.00")
                .compareTo(recuperada.getSaldo())
        );

        assertEquals(
            EstatusCuenta.ACTIVA,
            recuperada.getEstatus()
        );
    }

    @Test
    @DisplayName("P3: buscar por número existente e inexistente")
    void buscarCuentaPorNumero() {

        Cuenta cuenta = new Cuenta(
            "1000000003",
            "Carla Díaz",
            new BigDecimal("200.00")
        );

        cuentaRepository.save(cuenta);

        em.flush();
        em.clear();

        Optional<Cuenta> encontrada =
            cuentaRepository.findByNumero("1000000003");

        assertTrue(encontrada.isPresent());

        assertEquals(
            "Carla Díaz",
            encontrada.orElseThrow().getTitular()
        );

        Optional<Cuenta> inexistente =
            cuentaRepository.findByNumero("9999999999");

        assertTrue(inexistente.isEmpty());
    }

    @Test
    @DisplayName("P4: eliminar una cuenta de la base de datos")
    void eliminarCuenta() {

        Cuenta cuenta = new Cuenta(
            "1000000004",
            "Daniel Ruiz",
            BigDecimal.ZERO
        );

        Cuenta guardada = cuentaRepository.save(cuenta);

        Long id = guardada.getId();

        em.flush();
        em.clear();

        assertTrue(
            cuentaRepository.findById(id).isPresent()
        );

        cuentaRepository.deleteById(id);

        em.flush();
        em.clear();

        assertTrue(
            cuentaRepository.findById(id).isEmpty()
        );
    }

    @Test
    @DisplayName("P5: buscar titulares ignorando mayúsculas")
    void buscarTitularesIgnorandoMayusculas() {

        cuentaRepository.save(
            new Cuenta(
                "1000000011",
                "Ana López",
                BigDecimal.ZERO
            )
        );

        cuentaRepository.save(
            new Cuenta(
                "1000000012",
                "Bea Ruiz",
                BigDecimal.ZERO
            )
        );

        cuentaRepository.save(
            new Cuenta(
                "1000000013",
                "Joana Díaz",
                BigDecimal.ZERO
            )
        );

        em.flush();
        em.clear();

        List<Cuenta> resultado =
            cuentaRepository
                .findByTitularContainingIgnoreCase("ANA");

        assertEquals(2, resultado.size());

        assertTrue(
            resultado.stream().anyMatch(
                c -> c.getTitular().equals("Ana López")
            )
        );

        assertTrue(
            resultado.stream().anyMatch(
                c -> c.getTitular().equals("Joana Díaz")
            )
        );
    }

    @Test
    @DisplayName("P6: no permite números de cuenta duplicados")
    void rechazarNumeroDuplicado() {

        Cuenta primera = new Cuenta(
            "1000000020",
            "Ana López",
            BigDecimal.ZERO
        );

        cuentaRepository.saveAndFlush(primera);

        em.clear();

        Cuenta segunda = new Cuenta(
            "1000000020",
            "Bea Ruiz",
            BigDecimal.ZERO
        );

        assertThrows(
            DataIntegrityViolationException.class,
            () -> cuentaRepository.saveAndFlush(segunda)
        );
    }
}
