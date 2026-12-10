package mx.taller.cuentas_api.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

/**
 * Material base del módulo 7: el cuerpo JSON de POST /cuentas y de PUT /cuentas/{id}.
 * En PUT solo se usa el titular. Jackson lo llena con el constructor vacío y los setters.
 */
@Getter
@Setter
public class CuentaRequestDto {

    private String titular;
    private BigDecimal saldoInicial;
}
