package org.example.userservice.kafka;

import org.example.userservice.dto.Operation;
import org.example.userservice.dto.UserEventDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class UserEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(UserEventPublisher.class);

    private final KafkaTemplate<String, UserEventDto> kafkaTemplate;
    private final String topic;

    public UserEventPublisher(KafkaTemplate<String, UserEventDto> kafkaTemplate,
                              @Value("${app.kafka.topic:user-events}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publishCreated(String email) {
        UserEventDto event = new UserEventDto(Operation.CREATE, email);
        kafkaTemplate.send(topic, event);
        log.info("Событие CREATE отправлено в {}: {}", topic, email);
    }

    public void publishDeleted(String email) {
        UserEventDto event = new UserEventDto(Operation.DELETE, email);
        kafkaTemplate.send(topic, event);
        log.info("Событие DELETE отправлено в {}: {}", topic, email);
    }
}