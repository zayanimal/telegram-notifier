package com.zayanimal.telegram.notifier.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

@Validated
@ConfigurationProperties("telegram")
public record TelegramProperties(

    @NotBlank String baseUrl,

    @NotBlank String botToken,

    @NotBlank String chatId,

    @DefaultValue("HTML") @NotBlank String parseMode,

    @DefaultValue("5s") @NotNull Duration connectTimeout,

    @DefaultValue("10s") @NotNull Duration readTimeout
) {}
