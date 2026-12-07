package ru.bibikov.myblogbackapp.config.openapi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.info.Contact;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "My blog app Service API",
                version = "1.0.0",
                description = "Block API",
                contact = @Contact(
                        name = "Mikhail Bibikov",
                        email = "bibikovm1501@gmail.com",
                        url = "https://github.com/MihailBibikov/my-blog-back-app"
                ),
                license = @License(
                        name = "Apache License 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        )
)
public class OpenAPIConfig {
}
