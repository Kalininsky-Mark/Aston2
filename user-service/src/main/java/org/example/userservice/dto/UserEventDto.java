package org.example.userservice.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UserEventDto {

    private final Operation operation;
    private final String email;

    @JsonCreator
    public UserEventDto(@JsonProperty("operation") Operation operation,
                        @JsonProperty("email") String email) {
        this.operation = operation;
        this.email = email;
    }

    public Operation getOperation() { return operation; }
    public String getEmail() { return email; }
}