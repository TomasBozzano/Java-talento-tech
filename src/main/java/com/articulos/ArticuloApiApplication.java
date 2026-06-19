package com.articulos;

import org.springframework.boot.SpringApplication;
// Importa la anotación @SpringBootApplication que indica una app Spring Boot
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ArticuloApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ArticuloApiApplication.class, args);
    }
}
