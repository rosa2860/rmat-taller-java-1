
package mx.taller.cuentas_api.exception.mapper;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import mx.taller.cuentas_api.dto.ErrorDto;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.ReglaNegocioException;

@Provider
public class ReglaNegocioExceptionMapper
        implements ExceptionMapper<ReglaNegocioException> {

    @Override
    public Response toResponse(ReglaNegocioException ex) {

        Response.Status estado;

        if (ex instanceof DatoInvalidoException) {
            estado = Response.Status.BAD_REQUEST;
        } else {
            estado = Response.Status.CONFLICT;
        }

        return Response
                .status(estado)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ErrorDto(
                        ErrorDto.codigoDe(ex),
                        ex.getMessage()))
                .build();
    }
}
