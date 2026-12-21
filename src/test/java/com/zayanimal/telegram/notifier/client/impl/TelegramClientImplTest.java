package com.zayanimal.telegram.notifier.client.impl;

import com.zayanimal.telegram.notifier.exception.TelegramException;
import com.zayanimal.telegram.notifier.config.TelegramProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class TelegramClientImplTest {

    private static final String TOKEN = "123:SECRET";

    TelegramClientImpl client;

    MockRestServiceServer server;

    @BeforeEach
    void setUp() {
        var props = new TelegramProperties("https://tg.example", TOKEN, "42", "HTML",
            Duration.ofSeconds(1), Duration.ofSeconds(1));
        RestClient.Builder builder = RestClient.builder().baseUrl(props.baseUrl());
        server = MockRestServiceServer.bindTo(builder).build();
        client = new TelegramClientImpl(builder.build(), props);
    }

    @Test
    void sendsExpectedRequest() {
        server.expect(requestTo("https://tg.example/bot123:SECRET/sendMessage"))
            .andExpect(method(HttpMethod.POST))
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.text").value("Привет"))
            .andExpect(jsonPath("$.parse_mode").value("HTML"))
            .andExpect(jsonPath("$.chat_id").value("42"))
            .andRespond(withSuccess("{\"ok\":true}", MediaType.APPLICATION_JSON));

        client.sendMessage("Привет");
        server.verify();
    }

    @Test
    void non2xxThrowsWithoutToken() {
        server.expect(requestTo("https://tg.example/bot123:SECRET/sendMessage"))
            .andRespond(withStatus(HttpStatus.BAD_REQUEST));

        assertThatThrownBy(() -> client.sendMessage("x"))
            .isInstanceOf(TelegramException.class)
            .hasMessageContaining("400")
            .hasMessageNotContaining("SECRET");
    }

    @Test
    void networkErrorThrowsWithoutToken() {
        server.expect(requestTo("https://tg.example/bot123:SECRET/sendMessage"))
            .andRespond(request -> { throw new java.io.IOException("connection refused: " + request.getURI()); });

        assertThatThrownBy(() -> client.sendMessage("x"))
            .isInstanceOf(TelegramException.class)
            .hasMessageNotContaining("SECRET");
    }
}
