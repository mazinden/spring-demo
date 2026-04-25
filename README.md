# Демо: Spring Boot + springdoc-openapi

Минимальный пример, иллюстрирующий автогенерацию OpenAPI-спецификации
из аннотированного кода Spring Boot.

## Что внутри

```
spring-demo/
├── pom.xml
└── src/main/
    ├── java/com/example/demo/
    │   ├── DemoApplication.java          ← точка входа
    │   ├── controller/UserController.java ← REST-контроллер
    │   └── model/User.java                ← модель данных
    └── resources/
        └── application.properties         ← настройки
```

## Запуск

Требования: **Java 17+** и **Maven 3.6+**.

```bash
mvn spring-boot:run
```

Чистый запуск

```bash
mvn clean install
mvn spring-boot:run
```

Останавливаем приложение — Ctrl+C в терминале, где оно запущено

После запуска:

| Что                    | URL                                                    |
| ---------------------- | ------------------------------------------------------ |
| Swagger UI             | http://localhost:8080/swagger-ui.html                  |
| OpenAPI-спецификация (JSON) | http://localhost:8080/v3/api-docs                 |
| OpenAPI-спецификация (YAML) | http://localhost:8080/v3/api-docs.yaml            |

## Что демонстрирует код

Аннотации из `io.swagger.v3.oas.annotations.*`:

| Аннотация                 | Где                          | Что добавляет в спецификацию              |
| ------------------------- | ---------------------------- | ----------------------------------------- |
| `@Tag`                    | На классе контроллера         | Группа методов в Swagger UI               |
| `@Operation`              | На методе                     | `summary` и `description`                 |
| `@ApiResponses` / `@ApiResponse` | На методе              | Список возможных HTTP-ответов             |
| `@Parameter`              | На аргументе метода           | Описание и пример параметра               |
| `@Schema`                 | На классе модели или поле     | Описание и примеры в схеме данных         |

Аннотации Spring (`@RestController`, `@GetMapping`, `@PathVariable` и т. д.)
springdoc подхватывает автоматически — без них тоже получится спецификация,
но без описаний.

## Что попробовать на демо

1. Запустить, открыть Swagger UI, показать сгенерированную страницу.
2. Скачать YAML-спецификацию и открыть её в Swagger Editor — это та же
   спецификация, которую мы могли бы написать вручную.
3. Удалить аннотацию `@Operation` у одного из методов и пересобрать —
   увидеть, что `summary` и `description` пропали из Swagger UI.
4. Добавить новый метод (например, `PUT /{id}`) и увидеть,
   как он автоматически появляется в документации.

