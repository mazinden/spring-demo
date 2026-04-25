package com.example.demo.model;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Модель пользователя.
 *
 * Аннотация @Schema из springdoc-openapi позволяет добавить
 * описания и примеры полей — они попадут в сгенерированную
 * OpenAPI-спецификацию.
 */
@Schema(description = "Пользователь системы")
public class User {

    @Schema(description = "Уникальный идентификатор пользователя", example = "42")
    private Long id;

    @Schema(description = "Логин пользователя", example = "ivan_petrov")
    private String username;

    @Schema(description = "Адрес электронной почты", example = "ivan@example.com")
    private String email;

    public User() {
    }

    public User(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
