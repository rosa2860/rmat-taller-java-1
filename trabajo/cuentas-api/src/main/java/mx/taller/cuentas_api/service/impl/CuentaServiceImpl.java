package mx.taller.cuentas_api.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.service.CuentaService;

/**
 * Material base del módulo 6: esqueleto. Cada método se construye con una
 * prueba primero; las dependencias y el constructor llegan con la primera.
 */
@Service
public class CuentaServiceImpl implements CuentaService {

    @Override
    public Cuenta abrir(String titular, BigDecimal saldoInicial) {
        throw new UnsupportedOperationException("Pendiente: abrir");
    }

    @Override
    public Cuenta consultar(Long id) {
        throw new UnsupportedOperationException("Pendiente: consultar");
    }

    @Override
    public List<Cuenta> listar() {
        throw new UnsupportedOperationException("Pendiente: listar");
    }

    @Override
    public Cuenta actualizarTitular(Long id, String titular) {
        throw new UnsupportedOperationException("Pendiente: actualizarTitular");
    }

    @Override
    public void cerrar(Long id) {
        throw new UnsupportedOperationException("Pendiente: cerrar");
    }
}
