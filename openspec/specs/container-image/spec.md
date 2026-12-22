# container-image Specification

## Purpose
TBD - created by syncing change add-dockerfile. Update Purpose after archive.

## Requirements

### Requirement: Image from prebuilt jar
Проект SHALL содержать `Dockerfile` в корне, который собирает образ из готового jar в `target/` и MUST NOT компилировать проект внутри образа.

#### Scenario: Image built after packaging
- **WHEN** выполнен `mvn clean package`, затем `docker build`
- **THEN** образ собирается успешно и содержит jar приложения

#### Scenario: Jar is missing
- **WHEN** `docker build` запускается без jar в `target/`
- **THEN** сборка образа завершается ошибкой

### Requirement: Java 25 runtime
Приложение в контейнере MUST выполняться на Java 25.

#### Scenario: Runtime version
- **WHEN** в контейнере выполняется `java -version`
- **THEN** выводится версия 25

### Requirement: Container startup
Контейнер SHALL запускать сервис на порту 8080 от непривилегированного пользователя и получать конфигурацию из переменных окружения. Образ MUST NOT содержать токен и chat_id.

#### Scenario: Service starts with configuration
- **WHEN** контейнер запущен с `TELEGRAM_BOT_TOKEN` и `TELEGRAM_CHAT_ID`
- **THEN** сервис принимает запросы на порту 8080

#### Scenario: Missing configuration
- **WHEN** контейнер запущен без `TELEGRAM_BOT_TOKEN`
- **THEN** контейнер завершается с ошибкой валидации конфигурации
