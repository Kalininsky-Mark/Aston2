package org.example.userservice.customException;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(int userId) {
        super("User not found: id=" + userId);
    }

    public UserNotFoundException(String name) {
        super("User not found: name=" + name);
    }
}