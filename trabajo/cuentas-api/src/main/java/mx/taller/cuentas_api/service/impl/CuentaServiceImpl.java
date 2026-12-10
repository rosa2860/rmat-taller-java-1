package mx.taller.cuentas_api.service.impl;


import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas_api.exception.CuentaConSaldoException;
import mx.taller.cuentas_api.exception.CuentaNoEncontradaException;
import mx.taller.cuentas_api.model.Cuenta;
import mx.taller.cuentas_api.repository.CuentaRepository;
import mx.taller.cuentas_api.service.CuentaService;
import mx.taller.cuentas_api.service.NumeroCuentaService;

/**
 * Material base del módulo 6: esqueleto. Cada método se construye con una
 * prueba primero; las dependencias y el constructor llegan con la primera.
 */
@Service
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository cuentaRepository;

    private final NumeroCuentaService numeroCuentaService;

        public CuentaServiceImpl(
                CuentaRepository cuentaRepository,
                NumeroCuentaService numeroCuentaService) {

            this.cuentaRepository = cuentaRepository;
            this.numeroCuentaService = numeroCuentaService;
        }

    @Override
    public Cuenta abrir(String titular, BigDecimal saldoInicial) {

        String numero = numeroCuentaService.siguiente();

        Cuenta cuenta = new Cuenta(
            numero,
            titular,
            saldoInicial
        );

        return cuentaRepository.save(cuenta);
    }

    @Override
    public Cuenta consultar(Long id) {

        return cuentaRepository.findById(id)
            .orElseThrow(
                () -> new CuentaNoEncontradaException(id)
            );
    }

    @Override
    public List<Cuenta> listar() {
        return cuentaRepository.findAll();
    }

    @Override
    public void cerrar(Long id) {

        Cuenta cuenta = consultar(id);

        if (cuenta.getSaldo().compareTo(BigDecimal.ZERO) > 0) {

            throw new CuentaConSaldoException(
                "No se puede cerrar una cuenta con saldo"
            );
        }

        cuentaRepository.deleteById(id);
    }

    @Override
    public Cuenta actualizarTitular(Long id, String titular) {

        Cuenta cuenta = consultar(id);

        cuenta.actualizarTitular(titular);

        return cuentaRepository.save(cuenta);
    }

    
}
