package org.example.userservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Запрос на обновление пользователя (полное обновление, все поля обязательны)")
public class UpdateUserRequest {

    @Schema(description = "Имя", example = "Иван")
    @NotBlank
    private String name;
    @Schema(description = "Email", example = "ivan@example.com")
    @NotBlank @Email
    private String email;
    @Schema(description = "Возраст", example = "30")
    @NotNull
    private int age;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int  getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
