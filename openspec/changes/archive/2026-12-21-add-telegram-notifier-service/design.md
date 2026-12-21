## Context

Репозиторий пустой (greenfield). Нужен небольшой Spring Boot сервис, принимающий от клиентов `POST` с `{ "message": "..." }` и пересылающий текст в Telegram `sendMessage` через Cloudflare Worker прокси (`https://telegram-api.zaychikov-vl.workers.dev`). Прокси сохраняет формат Bot API: `/bot<TOKEN>/sendMessage`, тело `{ text, parse_mode, chat_id }`.

## Goals / Non-Goals

**Goals:**
- Maven-проект, Java 21, Spring Boot 3.x.
- Endpoint `POST /api/notifications` с контрактом `{ "message": "..." }`.
- Вызов Telegram API при каждом запросе; `parse_mode=HTML` и `chat_id` берутся из конфигурации.
- Секреты (токен) только через конфигурацию/env.
- Понятные HTTP-ответы при ошибках валидации и ошибках Telegram.

**Non-Goals:**
- Аутентификация клиентов сервиса, rate limiting, очереди/ретраи.
- Несколько получателей/чатов, выбор parse_mode клиентом.
- Хранение истории сообщений.

## Decisions

- **HTTP-клиент: Spring `RestClient`** (Spring Boot 3.2+) вместо `RestTemplate`/WebClient — синхронный, современный, без лишней реактивной зависимости (`spring-boot-starter-web` достаточно).
- **Конфигурация через `@ConfigurationProperties("telegram")`**: `base-url`, `bot-token`, `chat-id`, `parse-mode` (по умолчанию `HTML`). Токен и chat_id читаются из env (`TELEGRAM_BOT_TOKEN`, `TELEGRAM_CHAT_ID`) в `application.yml`; в репозиторий значения не попадают. Альтернатива — хардкод в коде: отвергнута из-за утечки секрета.
- **Слои**: `NotificationController` → `NotificationService` → `TelegramClient`. Тонкий контроллер, клиент легко мокается в тестах.
- **Структура пакетов** (`com.zayanimal.telegramnotifier`): `controller`, `dto`, `service` (интерфейс) + `service.impl`, `client` (интерфейс) + `client.impl`, `exception` (`TelegramException`, `ApiExceptionHandler`), `config`. Зависимости между слоями идут через интерфейсы; реализации — `NotificationServiceImpl`, `TelegramClientImpl`.
- **Контракт**: запрос `NotificationRequest(@NotBlank String message)`. Успех — `200 OK` с пустым телом (или `{ "status": "sent" }`); выбран `200` с телом `{ "status": "sent" }` для простоты клиентов.
- **Ошибки**: `@RestControllerAdvice` — `400` при невалидном запросе; `502 Bad Gateway` если Telegram вернул ошибку или недоступен. Тело ошибки `{ "error": "..." }`, без утечки токена/URL.
- **Тесты**: `@WebMvcTest` для контроллера и валидации; `MockRestServiceServer` для `TelegramClientImpl`.
- **Старт без токена**: валидация свойств при старте (`@Validated`, `@NotBlank`) — приложение падает сразу при отсутствии токена/chat_id, вместо ошибки в рантайме.

## Risks / Trade-offs

- [Токен из задачи раскрыт в чате] → Не сохранять в репозитории; рекомендовать перевыпустить токен через BotFather.
- [HTML parse_mode: некорректный HTML от клиента вызывает 400 у Telegram] → Возвращать `502` с сообщением об ошибке Telegram; клиент отвечает за валидную HTML-разметку.
- [Сервис без аутентификации — любой, кто достучится, шлёт сообщения] → Вне объёма; разворачивать во внутренней сети, добавить auth отдельным change.
- [Синхронный вызов блокирует поток] → Таймауты connect/read на `RestClient` (по умолчанию 5s/10s).
