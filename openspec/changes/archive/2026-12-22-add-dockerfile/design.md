## Context

Spring Boot 3.5.16, сборка Maven, артефакт `target/telegram-notifier-<version>.jar`. В `pom.xml` указан `java.version=21`, его нужно поднять до 25. Конфигурация секретов — через `TELEGRAM_BOT_TOKEN` и `TELEGRAM_CHAT_ID`.

## Goals / Non-Goals

**Goals:**
- Минимальный образ для запуска готового jar на Java 25.
- Проект компилируется и тестируется под Java 25.

**Non-Goals:**
- Multi-stage сборка из исходников.
- Переписывание кода с использованием новых возможностей Java 25.
- docker-compose, CI, публикация образа в registry.

## Decisions

- **`java.version=25` в `pom.xml`**: `spring-boot-starter-parent` передаёт значение в `maven.compiler.release`. Spring Boot 3.5.16 и Lombok 1.18.46 поддерживают Java 25, поэтому другие версии не меняются. Maven может работать и на более новом JDK: `release` фиксирует целевую версию.
- **Базовый образ `eclipse-temurin:25-jre`**: официальный, JRE без JDK, есть amd64 и arm64. Alpine-вариант меньше, но использует musl; distroless меньше, но сложнее в отладке.
- **Копирование `target/telegram-notifier-*.jar` в `/app/app.jar`**: не зависит от номера версии. Файл `*.jar.original` под шаблон не попадает. Альтернатива — `ARG JAR_FILE`: лишняя настройка для одного модуля.
- **Запуск от непривилегированного пользователя** (числовой UID): снижает ущерб при компрометации.
- **`ENTRYPOINT` в exec-форме** `java -jar /app/app.jar`: JVM получает PID 1 и корректно обрабатывает `SIGTERM`. Параметры JVM можно передать через `JAVA_TOOL_OPTIONS`.
- **`.dockerignore` по принципу allowlist**: исключить всё, кроме `target/*.jar`; `.env` и `.git` не попадают в контекст.

## Risks / Trade-offs

- [В `target/` нет jar] → `docker build` падает на `COPY`; порядок команд описан в README.
- [В `target/` устаревший jar] → собирать через `mvn clean package`.
- [В `target/` несколько jar разных версий] → `COPY` в один файл завершится ошибкой; помогает `mvn clean package`.
- [Окружения с JDK/JRE 21 перестанут собирать и запускать проект] → указать требование Java 25 в README.
