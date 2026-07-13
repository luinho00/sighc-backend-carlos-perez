package com.universidad.sighc;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "API SIGHC",
                version = "1.0.0",
                description = "Backend del Sistema Integral de Gestión Hotelera y Comercial",
                contact = @Contact(name = "Carlos Pérez", email = "cperez@ups.edu.ec")
        )
)
public class SighcBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SighcBackendApplication.class, args);
    }
}
