# telegram-notifier

Spring Boot сервис: принимает `POST /api/notifications` с `{ "message": "..." }` и пересылает текст в Telegram `sendMessage` (через прокси `https://telegram-api.zaychikov-vl.workers.dev`).

## Конфигурация

| Переменная | Обязательна | Описание |
|---|---|---|
| `TELEGRAM_BOT_TOKEN` | да | Токен бота (секрет, не коммитить) |
| `TELEGRAM_CHAT_ID` | да | ID чата-получателя |

`base-url`, `parse-mode` (по умолчанию `HTML`) и таймауты — в `src/main/resources/application.yml`. Без токена или chat_id приложение не запустится.

## Запуск

Устанавливать Maven не нужно: проект собирается через Maven Wrapper (`./mvnw`, в Windows — `mvnw.cmd`). Нужен JDK 25 (на JDK 27 компиляция падает). При первом запуске wrapper скачивает Maven 3.9.16, поэтому нужна сеть.

```bash
export TELEGRAM_BOT_TOKEN=...
export TELEGRAM_CHAT_ID=...
./mvnw spring-boot:run
```

## Docker

Для сборки нужны Docker и JDK 25 или новее. Проект внутри образа не компилируется: сначала соберите jar на хосте, затем образ.

```bash
./mvnw clean package
docker build -t telegram-notifier .
docker run --rm -p 8080:8080 \
  -e TELEGRAM_BOT_TOKEN \
  -e TELEGRAM_CHAT_ID \
  telegram-notifier
```

`-e` без значения передаёт переменную из окружения хоста. Параметры JVM можно задать через `JAVA_TOOL_OPTIONS`.

## Пример

```bash
curl -X POST http://localhost:8080/api/notifications \
  -H 'Content-Type: application/json' \
  -d '{"message":"<b>Насос</b> остановлен: давление 0.4 bar"}'
```

Ответы: `200 {"status":"sent"}`, `400` (пустой/отсутствующий `message`), `405` (не POST), `502 {"error":"..."}` (ошибка/недоступность Telegram).

## Тесты

```bash
./mvnw verify
```
