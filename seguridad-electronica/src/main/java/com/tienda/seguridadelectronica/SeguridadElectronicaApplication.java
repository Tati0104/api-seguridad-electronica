// src/main/java/com/tienda/seguridadelectronica/SeguridadElectronicaApplication.java
package com.tienda.seguridadelectronica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication
@EnableR2dbcRepositories
public class SeguridadElectronicaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SeguridadElectronicaApplication.class, args);
        System.out.println("🚀 API de Seguridad Electrónica iniciada correctamente!");
        System.out.println("📖 Documentación disponible en: http://localhost:8080");
        System.out.println("🔍 Prueba los endpoints con Postman");
    }
}