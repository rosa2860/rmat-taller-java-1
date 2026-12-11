package mx.taller.cuentas_api.service;

import java.util.List;

import mx.taller.cuentas_api.model.Sucursal;

public interface SucursalService {

    Sucursal crear(String clave, String nombre, String ciudad);

    Sucursal buscarPorId(Long id);

    List<Sucursal> listar();

    Sucursal actualizar(Long id, String nombre, String ciudad);

    void eliminar(Long id);
}
