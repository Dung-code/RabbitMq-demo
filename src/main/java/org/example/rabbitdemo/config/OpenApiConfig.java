package org.example.rabbitdemo.config;

import lombok.extern.log4j.Log4j2;
import org.springframework.core.env.Environment;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Log4j2
public class OpenApiConfig {
    @Autowired
    Environment env;
    @Bean
    public OpenAPI rabbitDemoOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Rabbit Demo API")
                        .description("Demo send message by Direct / Topic / Fanout / Headers Exchange")
                        .version("v1.0.0")
                        .license(new License().name("Apache 2.0").url("https://www.apache.org/licenses/LICENSE-2.0"))
                        .contact(new Contact().name("Your Name").email("you@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("RabbitMQ Docs")
                        .url("https://www.rabbitmq.com/documentation.html"));
    }

    @PostConstruct
    public void logSwaggerLinks() {
        String port = env.getProperty("server.port", "8080");
        log.info("Swagger UI:   http://localhost:{}/swagger-ui/index.html", port);
        log.info("OpenAPI JSON: http://localhost:{}/v3/api-docs", port);
    }
}
