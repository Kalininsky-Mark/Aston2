package org.example.userservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Запрос на создание пользователя (все поля обязательны)")
public class CreateUserRequest {

    @Schema(description = "Имя пользователя", example = "Иван")
    @NotBlank
    private String name;
    @Schema(description = "Email пользователя", example = "ivan@example.com")
    @NotBlank @Email
    private String email;
    @Schema(description = "Возраст пользователя", example = "30")
    @NotNull
    private int age;

    public CreateUserRequest(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int  getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
