package com.zayanimal.telegram.notifier.controller;

import com.zayanimal.telegram.notifier.dto.NotificationRequest;
import com.zayanimal.telegram.notifier.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    @PostMapping
    public Map<String, String> send(@Valid @RequestBody NotificationRequest request) {
        service.send(request.message());
        return Map.of("status", "sent");
    }
}
