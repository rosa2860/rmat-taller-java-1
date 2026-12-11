
package mx.taller.cuentas_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.taller.cuentas_api.model.Sucursal;

public interface SucursalRepository
        extends JpaRepository<Sucursal, Long> {

//buscar por Clave
    Optional<Sucursal> findByClave(String clave);
}
