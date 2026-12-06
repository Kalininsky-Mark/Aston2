package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.EmailSendRequest;
import org.example.dto.UserEventDto;
import org.example.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public ResponseEntity<Map<String, String>> sendEmail(@Valid @RequestBody EmailSendRequest request) {
        if (request.getOperation() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "operation is required"));
        }
        notificationService.send(request.getOperation(), request.getEmail());
        return ResponseEntity.accepted()
                .body(Map.of("status", "accepted"));
    }

//    public static class EmailSendResponse {
//        private final String status;
//        private final String email;
//        private final String operation;
//
//        public EmailSendResponse(String status, String email, String operation) {
//            this.status = status;
//            this.email = email;
//            this.operation = operation;
//        }
//
//        public EmailSendResponse(String status, String message) {
//            this(status, null, null);
//        }
//
//        public String getStatus() { return status; }
//        public String getEmail() { return email; }
//        public String getOperation() { return operation; }
//    }
}