package com.zayanimal.telegram.notifier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class TelegramNotifierApplication {

    public static void main(String[] args) {
        SpringApplication.run(TelegramNotifierApplication.class, args);
    }
}
