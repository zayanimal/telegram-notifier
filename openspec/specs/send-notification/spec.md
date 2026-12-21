# send-notification Specification

## Purpose
TBD - created by syncing change add-telegram-notifier-service. Update Purpose after archive.

## Requirements

### Requirement: Notification REST endpoint
Сервис SHALL предоставлять endpoint `POST /api/notifications`, принимающий JSON `{ "message": "<текст>" }`.

#### Scenario: Valid request accepted
- **WHEN** клиент отправляет `POST /api/notifications` с телом `{ "message": "<b>Насос</b> остановлен: давление 0.4 bar" }`
- **THEN** сервис отвечает `200 OK`

#### Scenario: Blank message rejected
- **WHEN** клиент отправляет `message`, равный пустой строке, состоящий из пробелов, либо не передаёт поле
- **THEN** сервис отвечает `400 Bad Request`, а Telegram API не вызывается

#### Scenario: Wrong HTTP method
- **WHEN** клиент вызывает `/api/notifications` методом `GET`
- **THEN** сервис отвечает `405 Method Not Allowed`

### Requirement: Forward message to Telegram
При каждом валидном запросе сервис MUST вызвать Telegram `sendMessage` по адресу `<base-url>/bot<token>/sendMessage` методом POST с телом `{ "text": <message>, "parse_mode": <настроенный parse_mode>, "chat_id": <настроенный chat_id> }`.

#### Scenario: Message forwarded
- **WHEN** сервис получает валидный запрос с `message = "Привет"`
- **THEN** на Telegram API отправляется POST с `text = "Привет"`, `parse_mode = "HTML"` и настроенным `chat_id`

### Requirement: Telegram failure handling
Если Telegram API недоступен или вернул не-2xx ответ, сервис SHALL ответить клиенту `502 Bad Gateway` с телом `{ "error": "<описание>" }`, не раскрывая токен бота.

#### Scenario: Telegram returns error
- **WHEN** Telegram API отвечает `400` на отправку
- **THEN** клиент получает `502 Bad Gateway` с полем `error`, не содержащим токен

#### Scenario: Telegram unreachable
- **WHEN** соединение с Telegram API не удаётся или истёк таймаут
- **THEN** клиент получает `502 Bad Gateway`

### Requirement: Externalized configuration
Токен бота, `chat_id`, `parse_mode` и base URL Telegram API MUST задаваться через конфигурацию (переменные окружения) и MUST NOT быть захардкожены в исходном коде. Приложение SHALL не запускаться, если токен или chat_id не заданы.

#### Scenario: Missing token
- **WHEN** приложение запускается без `TELEGRAM_BOT_TOKEN`
- **THEN** запуск завершается ошибкой валидации конфигурации
