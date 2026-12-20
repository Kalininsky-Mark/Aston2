package org.example.orderservice.dto;

import java.util.Objects;

public class OrderDto {

    private int id;
    private int userId;
    private String userName;
    private String status;

    public OrderDto() {
    }

    private OrderDto(Builder builder) {
        this.id = builder.id;
        this.userId = builder.userId;
        this.userName = builder.userName;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "OrderDto{" +
                "id=" + id +
                ", userId=" + userId +
                ", userName='" + userName + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

    public static class Builder {

        private int id;
        private int userId;
        private String userName;
        private String status;

        private Builder() {
        }

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder userId(int userId) {
            this.userId = userId;
            return this;
        }

        public Builder userName(String userName) {
            this.userName = userName;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public OrderDto build() {
            return new OrderDto(this);
        }
    }
}