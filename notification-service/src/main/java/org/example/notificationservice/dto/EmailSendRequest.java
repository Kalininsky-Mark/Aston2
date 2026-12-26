package org.example.notificationservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Запрос на отправку письма: операция и email получателя.
 *
 * <p>Поля валидируются при десериализации: {@code email} обязателен
 * и должен быть корректным адресом.</p>
 */
public class EmailSendRequest {

    /** Операция, которую нужно выполнить (CREATE или DELETE). */
    private Operation operation;

    /** Email получателя; не пустой и в корректном формате. */
    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    /** Создаёт пустой запрос (для десериализации). */
    public EmailSendRequest() {
    }

    /**
     * Создаёт запрос с указанными операцией и email.
     *
     * @param operation тип операции
     * @param email     email получателя
     */
    public EmailSendRequest(Operation operation, String email) {
        this.operation = operation;
        this.email = email;
    }

    /**
     * Возвращает операцию запроса.
     *
     * @return {@link Operation} или {@code null}, если не задана
     */
    public Operation getOperation() {
        return operation;
    }

    /**
     * Задаёт операцию запроса.
     *
     * @param operation тип операции
     */
    public void setOperation(Operation operation) {
        this.operation = operation;
    }

    /**
     * Возвращает email получателя.
     *
     * @return email или {@code null}, если не задан
     */
    public String getEmail() {
        return email;
    }

    /**
     * Задаёт email получателя.
     *
     * @param email email получателя
     */
    public void setEmail(String email) {
        this.email = email;
    }
}