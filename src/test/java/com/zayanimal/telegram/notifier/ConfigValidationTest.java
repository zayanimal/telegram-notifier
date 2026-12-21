package com.zayanimal.telegram.notifier;

import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ConfigValidationTest {

    @Test
    void failsToStartWithoutTokenAndChatId() {
        assertThatThrownBy(() -> new SpringApplicationBuilder(TelegramNotifierApplication.class)
            .web(WebApplicationType.NONE)
            .properties("telegram.bot-token=", "telegram.chat-id=", "server.port=0")
            .run())
            .hasStackTraceContaining("telegram");
    }
}
