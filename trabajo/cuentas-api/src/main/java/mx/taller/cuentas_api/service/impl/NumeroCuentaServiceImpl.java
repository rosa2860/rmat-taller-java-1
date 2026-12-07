package mx.taller.cuentas_api.service.impl;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import mx.taller.cuentas_api.service.NumeroCuentaService;

@Service
public class NumeroCuentaServiceImpl implements NumeroCuentaService {

    private final AtomicLong contador =
            new AtomicLong(1_000_000_000L);

    @Override
    public String siguiente() {
        return String.valueOf(contador.getAndIncrement());
    }
}
