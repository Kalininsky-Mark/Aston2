package org.example.service;

public interface MailSender {
    void send(String to, String subject, String text);
}