package com.zayanimal.telegram.notifier.client.impl;

import com.zayanimal.telegram.notifier.client.TelegramClient;
import com.zayanimal.telegram.notifier.exception.TelegramException;
import com.zayanimal.telegram.notifier.config.TelegramProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class TelegramClientImpl implements TelegramClient {

    private final RestClient telegramRestClient;
    
    private final TelegramProperties properties;

    @Override
    public void sendMessage(String text) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("text", text);
        body.put("parse_mode", properties.parseMode());
        body.put("chat_id", properties.chatId());

        try {
            telegramRestClient.post()
                .uri(uri -> uri.path("/bot" + properties.botToken() + "/sendMessage").build())
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .toBodilessEntity();

        } catch (RestClientResponseException e) {
            // Message intentionally omits URL (it contains the bot token).
            throw new TelegramException("Telegram API returned HTTP " + e.getStatusCode().value());
        } catch (RestClientException e) {
            throw new TelegramException("Telegram API is unreachable");
        }
    }
}
