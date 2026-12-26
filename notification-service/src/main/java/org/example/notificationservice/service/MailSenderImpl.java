package org.example.notificationservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class MailSenderImpl implements MailSender {

    private static final Logger log = LoggerFactory.getLogger(MailSenderImpl.class);

    @Override
    public void send(String to, String subject, String text) {
        log.info("[MAIL STUB] to={} subject=\"{}\" text=\"{}\"", to, subject, text);
    }
}