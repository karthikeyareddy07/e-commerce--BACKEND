package com.retail.backend.config;

import io.springfox.openapi.annotations.info.Info;
import io.springfox.openapi.annotations.info.Contact;
import io.springfox.openapi.annotations.info.License;
import io.springfox.openapi.annotations.OpenAPIDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(info = @Info(
        title = "Retail E-Commerce Backend API",
        description = "API for managing e-commerce products, categories, ratings, and orders",
        version = "2.0.0",
        contact = @Contact(name = "Retail Backend Team", email = "contact@retail-backend.com"),
        license = @License(name = "Apache 2.0", url = "https://www.apache.org/licenses/LICENSE-2.0")
))
@Configuration
public class OpenApiConfig {

}