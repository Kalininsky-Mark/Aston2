package org.example.service;

import org.example.dto.UserEventDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class MailSenderImpl implements MailSender{

    private static final Logger log = LoggerFactory.getLogger(MailSenderImpl.class);

    @Override
    public void send(UserEventDto event, String text) {
        log.info("[MAIL STUB] to={} operation={} text=\"{}\"",
                event.getEmail(), event.getOperation(), text);
    }
}
