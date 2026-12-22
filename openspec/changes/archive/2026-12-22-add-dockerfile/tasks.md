## 1. Переход на Java 25

- [x] 1.1 Изменить `java.version` в `pom.xml` с 21 на 25
- [x] 1.2 Выполнить `mvn clean verify` на JDK 25; убедиться, что тесты проходят и major version class-файлов равен 69

## 2. Файлы образа

- [x] 2.1 Создать `Dockerfile` в корне: `eclipse-temurin:25-jre`, копирование `target/telegram-notifier-*.jar` в `/app/app.jar`, непривилегированный пользователь, `EXPOSE 8080`, `ENTRYPOINT` в exec-форме
- [x] 2.2 Создать `.dockerignore`, пропускающий только `target/*.jar`

## 3. Документация

- [x] 3.1 Добавить в `README.md` раздел о Docker: `mvn clean package`, `docker build`, `docker run` с переменными окружения; указать, что нужен JDK 25 или новее

## 4. Проверка

- [x] 4.1 Выполнить `mvn clean package` и `docker build`
- [x] 4.2 Проверить, что в контейнере Java 25 и процесс работает не от root
- [x] 4.3 Запустить контейнер с тестовыми значениями переменных и убедиться, что `POST /api/notifications` с пустым `message` отвечает `400`; без токена контейнер завершается с ошибкой
