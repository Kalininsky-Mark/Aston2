package org.example.service;

import org.example.dto.UserEventDto;

public interface MailSender {
    void send(UserEventDto event, String text);
}
