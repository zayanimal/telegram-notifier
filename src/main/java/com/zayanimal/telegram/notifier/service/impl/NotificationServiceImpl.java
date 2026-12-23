package com.zayanimal.telegram.notifier.service.impl;

import com.zayanimal.telegram.notifier.client.TelegramClient;
import com.zayanimal.telegram.notifier.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final TelegramClient telegramClient;

    @Override
    public void send(String message) {
        try {
            telegramClient.sendMessage(message);
            log.info("Сообщение успешно отправлено");
        } catch (Exception e) {
            log.error("Ошибка во время отправки сообщения: {}", e.getMessage());
        }
    }
}
