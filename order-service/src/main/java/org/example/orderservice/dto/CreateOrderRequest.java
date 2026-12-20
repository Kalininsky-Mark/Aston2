package org.example.orderservice.dto;

public class CreateOrderRequest {

    private int userId;

    public CreateOrderRequest() {
    }

    public CreateOrderRequest(int userId) {
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "CreateOrderRequest{userId=" + userId + '}';
    }
}