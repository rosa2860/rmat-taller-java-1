package mx.taller.cuentas.repository;

import java.util.List;
import java.util.Optional;

import mx.taller.cuentas.model.Cuenta;

/**
 * Material base del módulo 6. Las cuatro firmas son las mismas que tendrá
 * JpaRepository en el módulo 9: así las pruebas del servicio no cambian.
 */
public interface CuentaRepository {

    Cuenta save(Cuenta cuenta);

    Optional<Cuenta> findById(Long id);

    List<Cuenta> findAll();

    void deleteById(Long id);
}
