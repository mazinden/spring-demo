package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа приложения.
 *
 * После запуска доступны:
 *   Swagger UI:        http://localhost:8080/swagger-ui.html
 *   Спецификация JSON: http://localhost:8080/v3/api-docs
 *   Спецификация YAML: http://localhost:8080/v3/api-docs.yaml
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
