package org.example.userservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Пользователь")
public class UserResponse {

    @Schema(description = "Идентификатор", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private int id;
    @Schema(description = "Имя пользователя", example = "Иван")
    private String name;
    @Schema(description = "Email пользователя", example = "ivan@example.com")
    private String email;
    @Schema(description = "Возраст пользователя", example = "30")
    private int age;
    @Schema(description = "Дата и время создания пользователя", example = "2026-12-12T10:15:30")
    private LocalDateTime created_at;


    public UserResponse(int id, String name, String email, int age, LocalDateTime created_at){
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.created_at = created_at;
    }

    public int  getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int  getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public LocalDateTime getCreated_at() {
        return created_at;
    }
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name=" + name +
                ", email=" + email +
                ", age=" + age +
                ", created_at=" + created_at +
                "}";
    }
}
