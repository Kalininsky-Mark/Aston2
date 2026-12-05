package org.example.service;

import org.example.dto.UserEventDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final MailSender mailSender;

    public NotificationService(MailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void send(UserEventDto event) {
        if (event == null || event.getEmail() == null || event.getEmail().isBlank()) {
            log.warn("Пропущено событие без email: {}", event);
            return;
        }
        if (event.getOperation() == null) {
            log.warn("Пропущено событие без operation: {}", event);
            return;
        }

        String text = switch (event.getOperation()) {
            case CREATE -> "Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.";
            case DELETE -> "Здравствуйте! Ваш аккаунт был удалён.";
        };

        mailSender.send(event, text);
        log.info("Уведомление обработано: {} -> {}", event.getOperation(), event.getEmail());
    }
}