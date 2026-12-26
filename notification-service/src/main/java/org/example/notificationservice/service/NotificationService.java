package org.example.notificationservice.service;

import org.example.notificationservice.dto.Operation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);
    private static final String ACCOUNT_DELETED_TEXT = "Здравствуйте! Ваш аккаунт был удалён.";
    private static final String ACCOUNT_CREATED_TEXT = "Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.";


    private final MailSender mailSender;

    public NotificationService(MailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void send(Operation operation, String email) {
        if (operation == null || email == null || email.isBlank()) {
            log.warn("Пропущено событие без email или operation: {} {}", operation, email);
            return;
        }

        String text = switch (operation) {
            case CREATE -> ACCOUNT_CREATED_TEXT;
            case DELETE -> ACCOUNT_DELETED_TEXT;
        };

        mailSender.send(email, "Уведомление", text);
        log.info("Уведомление обработано: {} -> {}", operation, email);
    }
}