package com.ltp.contacts;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Contacts API", description = "API for managing contacts", version = "1.0"))
public class OpenAPIConfig {
}