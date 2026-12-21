package com.zayanimal.telegram.notifier.service.impl;

import com.zayanimal.telegram.notifier.client.TelegramClient;
import com.zayanimal.telegram.notifier.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final TelegramClient telegramClient;

    @Override
    public void send(String message) {
        telegramClient.sendMessage(message);
    }
}
