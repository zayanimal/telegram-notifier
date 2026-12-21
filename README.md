# telegram-notifier

Spring Boot сервис: принимает `POST /api/notifications` с `{ "message": "..." }` и пересылает текст в Telegram `sendMessage` (через прокси `https://telegram-api.zaychikov-vl.workers.dev`).

## Конфигурация

| Переменная | Обязательна | Описание |
|---|---|---|
| `TELEGRAM_BOT_TOKEN` | да | Токен бота (секрет, не коммитить) |
| `TELEGRAM_CHAT_ID` | да | ID чата-получателя |

`base-url`, `parse-mode` (по умолчанию `HTML`) и таймауты — в `src/main/resources/application.yml`. Без токена или chat_id приложение не запустится.

## Запуск

```bash
export TELEGRAM_BOT_TOKEN=...
export TELEGRAM_CHAT_ID=...
mvn spring-boot:run
```

## Пример

```bash
curl -X POST http://localhost:8080/api/notifications \
  -H 'Content-Type: application/json' \
  -d '{"message":"<b>Насос</b> остановлен: давление 0.4 bar"}'
```

Ответы: `200 {"status":"sent"}`, `400` (пустой/отсутствующий `message`), `405` (не POST), `502 {"error":"..."}` (ошибка/недоступность Telegram).

## Тесты

```bash
mvn verify
```
