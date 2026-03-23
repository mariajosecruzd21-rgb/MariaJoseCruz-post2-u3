package com.universidad.tiendavirtual;
import com.universidad.tiendavirtual.decorator.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class DecoratorConfig {
    // Cadena: Auditoria → Validacion → Logging → Base
    @Bean("ordenCompleto")
    public OrdenServicio ordenServicioCompleto(
            @Qualifier("ordenBase") OrdenServicio base) {
        return new AuditoriaDecorator(
                new ValidacionDecorator(
                        new LoggingDecorator(base)));
    }
}
