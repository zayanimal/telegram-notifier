package com.zayanimal.telegram.notifier.controller;

import com.zayanimal.telegram.notifier.client.TelegramClient;
import com.zayanimal.telegram.notifier.exception.ApiExceptionHandler;
import com.zayanimal.telegram.notifier.exception.TelegramException;
import com.zayanimal.telegram.notifier.service.impl.NotificationServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NotificationController.class)
@Import({NotificationServiceImpl.class, ApiExceptionHandler.class})
class NotificationControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    TelegramClient telegramClient;

    @Test
    void validRequestReturns200() throws Exception {
        mvc.perform(post("/api/notifications").contentType(MediaType.APPLICATION_JSON)
                    .content("{\"message\":\"<b>Насос</b> остановлен\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("sent"));

        verify(telegramClient).sendMessage("<b>Насос</b> остановлен");
    }

    @Test
    void blankMessageReturns400() throws Exception {
        for (String body : new String[]{"{\"message\":\"\"}", "{\"message\":\"   \"}", "{}"}) {
            mvc.perform(post("/api/notifications").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());
        }

        verify(telegramClient, never()).sendMessage(anyString());
    }

    @Test
    void getReturns405() throws Exception {
        mvc.perform(get("/api/notifications")).andExpect(status().isMethodNotAllowed());
    }

    @Test
    void telegramFailureReturns502() throws Exception {
        doThrow(new TelegramException("Telegram API returned HTTP 400")).when(telegramClient).sendMessage(anyString());
        mvc.perform(post("/api/notifications").contentType(MediaType.APPLICATION_JSON)
                .content("{\"message\":\"hi\"}"))
            .andExpect(status().isBadGateway())
            .andExpect(jsonPath("$.error").value("Telegram API returned HTTP 400"));
    }
}
