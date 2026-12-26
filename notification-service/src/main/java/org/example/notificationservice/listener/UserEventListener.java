package org.example.notificationservice.listener;

import org.example.notificationservice.dto.UserEventDto;
import org.example.notificationservice.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserEventListener {

    private static final Logger log = LoggerFactory.getLogger(UserEventListener.class);

    private final NotificationService notificationService;

    public UserEventListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "${app.kafka.topic:user-events}", groupId = "notification-service")
    public void handle(UserEventDto event) {
        log.info("Получено событие из Kafka: {}", event);
        notificationService.send(event.getOperation(), event.getEmail());
    }
}