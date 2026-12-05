package org.example.controller;

import org.example.dto.UserEventDto;
import org.example.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public ResponseEntity<EmailSendResponse> sendEmail(@RequestBody UserEventDto event) {
        if (event == null || event.getEmail() == null || event.getEmail().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new EmailSendResponse("error", "email is required"));
        }
        if (event.getOperation() == null) {
            return ResponseEntity.badRequest()
                    .body(new EmailSendResponse("error", "operation is required"));
        }

        notificationService.send(event);
        return ResponseEntity.ok(
                new EmailSendResponse("sent", event.getEmail(), event.getOperation().name()));
    }

    public static class EmailSendResponse {
        private final String status;
        private final String email;
        private final String operation;

        public EmailSendResponse(String status, String email, String operation) {
            this.status = status;
            this.email = email;
            this.operation = operation;
        }

        public EmailSendResponse(String status, String message) {
            this(status, null, null);
        }

        public String getStatus() { return status; }
        public String getEmail() { return email; }
        public String getOperation() { return operation; }
    }
}