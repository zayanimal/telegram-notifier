package com.zayanimal.telegram.notifier.dto;

import jakarta.validation.constraints.NotBlank;

public record NotificationRequest(@NotBlank String message) {
}
