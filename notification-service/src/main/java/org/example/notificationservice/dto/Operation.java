package org.example.notificationservice.dto;

/**
 * Возможные операции над ресурсом.
 *
 * <p>Используется, например, в DTO запросов и событий,
 * где нужно указать тип выполняемого действия.</p>
 */
public enum Operation {

    /** Создание ресурса. */
    CREATE,

    /** Удаление ресурса. */
    DELETE
}