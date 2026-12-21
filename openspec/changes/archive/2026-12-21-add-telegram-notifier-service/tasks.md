## 1. Project Setup

- [x] 1.1 Создать `pom.xml` (Spring Boot 3.x parent, Java 21, зависимости: web, validation, test)
- [x] 1.2 Создать главный класс `TelegramNotifierApplication`
- [x] 1.3 Создать `application.yml` с `telegram.base-url`, `telegram.bot-token=${TELEGRAM_BOT_TOKEN}`, `telegram.chat-id=${TELEGRAM_CHAT_ID}`, `telegram.parse-mode=HTML`
- [x] 1.4 Добавить `.gitignore` (target/, .env, IDE-файлы)

## 2. Telegram Client

- [x] 2.1 Реализовать `TelegramProperties` (`@ConfigurationProperties`, `@Validated`, `@NotBlank` для токена и chat_id)
- [x] 2.2 Настроить бин `RestClient` с таймаутами connect/read
- [x] 2.3 Реализовать интерфейс `TelegramClient` и `TelegramClientImpl` (`client.impl`) с `sendMessage(text)`: POST `/bot<token>/sendMessage` с `{text, parse_mode, chat_id}`
- [x] 2.4 Бросать `TelegramException` при не-2xx ответе или сетевой ошибке (без токена в сообщении)

## 3. REST API

- [x] 3.1 Создать DTO `NotificationRequest(@NotBlank String message)` (пакет `dto`)
- [x] 3.2 Реализовать интерфейс `NotificationService`, `NotificationServiceImpl` (`service.impl`) и `NotificationController` (`POST /api/notifications`, ответ `200` `{ "status": "sent" }`)
- [x] 3.3 Реализовать `@RestControllerAdvice` (`ApiExceptionHandler`, пакет `exception`): `400` при невалидном запросе, `502` с `{ "error": ... }` при `TelegramException`

## 4. Tests

- [x] 4.1 `@WebMvcTest` контроллера: валидный запрос, пустой/отсутствующий message (400), неверный метод (405), ошибка Telegram (502)
- [x] 4.2 Тест `TelegramClientImpl` с `MockRestServiceServer`: проверка URL, тела запроса, обработка ошибок
- [x] 4.3 Тест, что приложение не стартует без токена/chat_id

## 5. Docs & Verification

- [x] 5.1 Написать `README.md`: запуск, переменные окружения, пример `curl`
- [x] 5.2 Выполнить `mvn verify` — все тесты проходят
