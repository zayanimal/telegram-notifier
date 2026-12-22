## 1. Генерация wrapper

- [x] 1.1 Выполнить `mvn wrapper:wrapper -Dtype=only-script -Dmaven=3.9.16`
- [x] 1.2 Скачать дистрибутив, сверить с `.sha512` на Maven Central и добавить `distributionSha256Sum` в `.mvn/wrapper/maven-wrapper.properties`
- [x] 1.3 Убедиться, что `mvnw` исполняемый и `maven-wrapper.jar` отсутствует

## 2. Документация

- [x] 2.1 Заменить в `README.md` команды `mvn` на `./mvnw` и указать, что при первом запуске нужна сеть

## 3. Проверка

- [x] 3.1 С пустым `MAVEN_USER_HOME` выполнить `./mvnw -v` и убедиться, что выводится 3.9.16
- [x] 3.2 С пустым `MAVEN_USER_HOME` и неверной контрольной суммой убедиться, что wrapper завершается с ошибкой, затем вернуть правильную
- [x] 3.3 Выполнить `./mvnw clean verify`
