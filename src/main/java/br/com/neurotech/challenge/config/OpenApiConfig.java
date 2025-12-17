package br.com.neurotech.challenge.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Challenge Java Developer API",
                version = "1.0",
                description = "API de avaliação de crédito"
        )
)
@Configuration
public class OpenApiConfig {
}
