package mx.taller.cuentas_api.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

/**
 * Material base del módulo 7: el cuerpo JSON de los abonos y cargos (extensión opcional).
 */
@Getter
@Setter
public class OperacionRequestDto {

    private BigDecimal monto;
}
