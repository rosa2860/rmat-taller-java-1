package mx.taller.cuentas_api.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas_api.exception.ClaveDuplicadaException;
import mx.taller.cuentas_api.exception.SucursalNoEncontradaException;
import mx.taller.cuentas_api.model.Sucursal;
import mx.taller.cuentas_api.repository.SucursalRepository;
import mx.taller.cuentas_api.service.SucursalService;

@Service
public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalServiceImpl(
            SucursalRepository sucursalRepository) {

        this.sucursalRepository = sucursalRepository;
    }


    @Override
    public Sucursal crear(
            String clave, String nombre, String ciudad) {

        if (sucursalRepository.findByClave(clave).isPresent()) {

            throw new ClaveDuplicadaException(clave);
        }

        Sucursal sucursal = new Sucursal(
            clave, nombre, ciudad
        );

        return sucursalRepository.save(sucursal);
    }

    @Override
    public Sucursal buscarPorId(Long id) {

        return sucursalRepository.findById(id)
            .orElseThrow(
                () -> new SucursalNoEncontradaException(id)
            );
    }

    @Override
    public List<Sucursal> listar() {

        return sucursalRepository.findAll();
    }

    @Override
    public Sucursal actualizar(
            Long id, String nombre, String ciudad) {

        Sucursal sucursal = buscarPorId(id);

        sucursal.actualizar(nombre, ciudad);

        return sucursalRepository.save(sucursal);
    }

    @Override
    public void eliminar(Long id) {

        buscarPorId(id);

        sucursalRepository.deleteById(id);
    }
}
