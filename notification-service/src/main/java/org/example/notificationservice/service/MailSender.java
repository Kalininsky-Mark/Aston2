package org.example.notificationservice.service;

/**
 * Отправка электронной почты.
 *
 * <p>Реализации отвечают за доставку письма по адресу {@code to}
 * с темой {@code subject} и телом {@code text}.</p>
 */
public interface MailSender {

    /**
     * Отправляет письмо.
     *
     * @param to      адрес получателя; не должен быть {@code null} или пустым
     * @param subject тема письма; не должна быть {@code null}
     * @param text    тело письма; не должно быть {@code null}
     * @throws IllegalArgumentException если {@code to} или {@code subject} — {@code null}
     */
    void send(String to, String subject, String text);
}