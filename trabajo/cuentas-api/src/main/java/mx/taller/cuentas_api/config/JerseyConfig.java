
package mx.taller.cuentas_api.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import mx.taller.cuentas_api.exception.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas_api.exception.mapper.ReglaNegocioExceptionMapper;
import mx.taller.cuentas_api.resource.CuentaResource;
import mx.taller.cuentas_api.resource.SucursalResource;

@Configuration
public class JerseyConfig {

    @Bean
    public ResourceConfig resourceConfig() {

        ResourceConfig config = new ResourceConfig();

        config.register(CuentaResource.class);
        config.register(RecursoNoEncontradoExceptionMapper.class);
        config.register(ReglaNegocioExceptionMapper.class);
        config.register(SucursalResource.class);

        return config;
    }
}
