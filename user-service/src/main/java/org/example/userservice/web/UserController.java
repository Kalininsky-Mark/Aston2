package org.example.userservice.web;

import org.example.userservice.service.UserService;
import org.example.userservice.dto.CreateUserRequest;
import org.example.userservice.dto.UpdateUserRequest;
import org.example.userservice.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.example.userservice.assembler.UserModelAssembler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Пользователи", description = "Управление пользователями")
public class UserController {

    private final UserService userService;
    private final UserModelAssembler assembler;

    public UserController(UserService userService, UserModelAssembler assembler) {
        this.userService = userService;
        this.assembler = assembler;
    }

    @Operation(summary = "Получить пользователя по id",
            description = "Возвращает пользователя с указанным идентификатором, включая ссылки для навигации")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Пользователь найден"),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден")
    })
    @GetMapping("/{id}")
    public EntityModel<UserResponse> getById(@PathVariable @Parameter(description = "Идентификатор пользователя", example = "1") int id) {
        UserResponse response = userService.getById(id);
        return assembler.toModel(response);
    }

    @Operation(summary = "Получить всех пользователей", description = "Возвращает список пользователей со ссылкой на коллекцию")
    @ApiResponse(responseCode = "200", description = "Список получен")
    @GetMapping
    public CollectionModel<EntityModel<UserResponse>> getAll() {
        List<UserResponse> users = userService.getAll();
        List<EntityModel<UserResponse>> models = users.stream()
                .map(assembler::toModel)
                .toList();
        return CollectionModel.of(models,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(UserController.class).getAll()).withSelfRel());
    }

    @Operation(summary = "Создать пользователя", description = "Создаёт пользователя и возвращает его со ссылкой self")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Пользователь создан"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные запроса")
    })
    @PostMapping
    public ResponseEntity<EntityModel<UserResponse>> create(@Valid @RequestBody CreateUserRequest request) {
        UserResponse response = userService.create(request);
        EntityModel<UserResponse> model = assembler.toModel(response);
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @Operation(summary = "Обновить пользователя", description = "Полное обновление пользователя по id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Пользователь обновлён"),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные")
    })
    @PutMapping("/{id}")
    public EntityModel<UserResponse> update(@PathVariable @Parameter(description = "Идентификатор пользователя", example = "1") int id,
                                            @Valid @RequestBody UpdateUserRequest request) {
        return assembler.toModel(userService.update(id, request));
    }

    @Operation(summary = "Удалить пользователя", description = "Удаляет пользователя по id")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Пользователь удалён"),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Parameter(description = "Идентификатор пользователя", example = "1") int id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Удалить всех пользователей", description = "Очищает всю коллекцию пользователей")
    @ApiResponse(responseCode = "204", description = "Коллекция очищена")
    @DeleteMapping
    public ResponseEntity<Void> clear() {
        userService.clear();
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Найти пользователя по имени", description = "Возвращает первого пользователя с указанным именем")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Пользователь найден"),
            @ApiResponse(responseCode = "404", description = "Пользователь с таким именем не найден")
    })
    @GetMapping("/by-name")
    public EntityModel<UserResponse> getByName(@RequestParam @Parameter(description = "Имя пользователя", example = "Иван") String name) {
        return assembler.toModel(userService.getByName(name));
    }
}
