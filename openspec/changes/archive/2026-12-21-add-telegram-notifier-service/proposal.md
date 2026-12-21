## Why

Клиентам нужен простой единый способ отправлять уведомления в Telegram, не зная деталей Telegram Bot API (токен бота, chat_id, parse_mode). Сервис-прослойка скрывает эти детали за минимальным REST-контрактом `{ "message": "..." }`.

## What Changes

- Новый Maven-проект на Java + Spring Boot (`telegram-notifier`).
- REST endpoint `POST /api/notifications` с телом `{ "message": "<текст>" }`.
- При вызове сервис автоматически вызывает Telegram API `sendMessage` (через прокси `https://telegram-api.zaychikov-vl.workers.dev/bot<TOKEN>/sendMessage`) с телом `{ "text": <message>, "parse_mode": "HTML", "chat_id": <chat_id> }`.
- Токен бота, base URL, `chat_id` и `parse_mode` задаются конфигурацией (переменные окружения), а не хардкодятся в коде.
- Валидация входящего запроса и внятные ответы об ошибках (в т.ч. при сбое Telegram API).

## Capabilities

### New Capabilities
- `send-notification`: REST API приёма сообщения от клиента и его пересылки в Telegram через `sendMessage`.

### Modified Capabilities
<!-- Нет существующих capabilities -->

## Impact

- Новый код: Spring Boot приложение, контроллер, клиент Telegram, конфигурация.
- Зависимости: `spring-boot-starter-web`, `spring-boot-starter-validation`, `spring-boot-starter-test`.
- Внешняя система: Telegram API (через Cloudflare Worker прокси).
- Безопасность: токен бота является секретом — передаётся только через env-переменную `TELEGRAM_BOT_TOKEN`, не коммитится в репозиторий. Токен, использованный в описании задачи, следует считать скомпрометированным и при возможности перевыпустить.
