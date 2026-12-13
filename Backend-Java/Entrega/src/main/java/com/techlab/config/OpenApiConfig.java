package com.techlab.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Información general que muestra la documentación Swagger (/swagger-ui.html).
 * Los endpoints se documentan automáticamente a partir de los @RestController.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI techLabOpenApi() {
        return new OpenAPI()
                // URL relativa: la documentación apunta al mismo servidor desde donde se abre
                // (sirve igual en localhost y en la copia estática docs.html)
                .servers(List.of(new Server().url("/").description("Servidor actual")))
                .info(new Info()
                        .title("API E-Commerce Sibelius Coffee | TechLab")
                        .version("1.0.0")
                        .description("API REST de gestión de productos, categorías, usuarios y pedidos "
                                + "con control de stock. Java 17 + Spring Boot 3 + Spring Data JPA + MySQL.")
                        .contact(new Contact()
                                .name("Tomás Ferrer")
                                .url("https://github.com/FerrerThomas/TalentoTech/tree/main/Backend-Java/Entrega")));
    }
}
