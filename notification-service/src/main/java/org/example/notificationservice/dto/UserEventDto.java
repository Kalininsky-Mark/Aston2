package org.example.notificationservice.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Событие, связанное с пользователем: действие и email, к которому оно относится.
 *
 * <p>Десериализуется из JSON Джексоном: поля {@code operation} и {@code email}
 * обязательны и маппятся на одноимённые свойства JSON.</p>
 */
public class UserEventDto {

    /** Выполняемая операция (CREATE или DELETE). */
    private final Operation operation;

    /** Email пользователя, к которому относится событие. */
    private final String email;

    /**
     * Создаёт DTO события пользователя.
     *
     * @param operation тип операции — {@code CREATE} или {@code DELETE}
     * @param email     email пользователя; не должен быть {@code null}
     */
    @JsonCreator
    public UserEventDto(@JsonProperty("operation") Operation operation,
                        @JsonProperty("email") String email) {
        this.operation = operation;
        this.email = email;
    }

    /**
     * Возвращает операцию события.
     *
     * @return {@link Operation} — {@code CREATE} или {@code DELETE}
     */
    public Operation getOperation() { return operation; }

    /**
     * Возвращает email пользователя.
     *
     * @return email, указанный в событии
     */
    public String getEmail() { return email; }
}