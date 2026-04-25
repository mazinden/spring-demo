package com.example.demo.controller;

import com.example.demo.model.User;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST-контроллер для работы с пользователями.
 *
 * Все аннотации из пакета io.swagger.v3.oas.annotations
 * подхватываются библиотекой springdoc-openapi и попадают
 * в сгенерированную OpenAPI-спецификацию.
 */
@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "Операции с пользователями")
public class UserController {

    @GetMapping
    @Operation(
            summary = "Получить список всех пользователей",
            description = "Возвращает массив объектов User. В демо возвращается пустой список."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Список пользователей получен")
    })
    public List<User> getUsers() {
        return List.of();
    }

    @PostMapping
    @Operation(
            summary = "Создать нового пользователя",
            description = "Принимает объект User в теле запроса и возвращает его обратно."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Пользователь создан"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные в запросе")
    })
    public User createUser(@RequestBody User user) {
        return user;
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Удалить пользователя по ID",
            description = "Удаляет пользователя с указанным идентификатором. Возвращает 204 при успехе."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Пользователь удалён"),
            @ApiResponse(responseCode = "404", description = "Пользователь с таким ID не найден")
    })
    public ResponseEntity<Void> deleteUser(
            @Parameter(description = "Идентификатор пользователя", example = "42")
            @PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
}
