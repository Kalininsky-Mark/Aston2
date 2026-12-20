package org.example.orderservice.dto;

import java.time.LocalDateTime;

public class UserDto {

    private int id;
    private String name;
    private String email;
    private int age;
    private LocalDateTime created_at;


    public UserDto(int id, String name, String email, int age, LocalDateTime created_at){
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
