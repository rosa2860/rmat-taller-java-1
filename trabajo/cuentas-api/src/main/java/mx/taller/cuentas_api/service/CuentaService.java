package mx.taller.cuentas_api.service;

import java.math.BigDecimal;
import java.util.List;

import mx.taller.cuentas_api.model.Cuenta;

/** Material base del módulo 6: el contrato del servicio de cuentas. */
public interface CuentaService {

    Cuenta abrir(String titular, BigDecimal saldoInicial);

    Cuenta consultar(Long id);

    List<Cuenta> listar();

    Cuenta actualizarTitular(Long id, String titular);

    void cerrar(Long id);
}
