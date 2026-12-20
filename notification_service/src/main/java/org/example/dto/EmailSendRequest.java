package org.example.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class EmailSendRequest {

    private Operation operation;

    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    public EmailSendRequest() {
    }

    public EmailSendRequest(Operation operation, String email) {
        this.operation = operation;
        this.email = email;
    }

    public Operation getOperation() {
        return operation;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}