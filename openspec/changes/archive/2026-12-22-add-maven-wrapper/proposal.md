## Why

Сборка сейчас зависит от Maven, установленного на машине разработчика, и его версия нигде не зафиксирована. Maven Wrapper закрепляет версию в репозитории и позволяет собрать проект без предварительной установки Maven.

## What Changes

- Добавить Maven Wrapper: `mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`.
- Зафиксировать версию Maven 3.9.16.
- Заменить в README команды `mvn` на `./mvnw`.

## Capabilities

### New Capabilities
- `build-tooling`: сборка проекта через Maven Wrapper с зафиксированной версией Maven.

### Modified Capabilities

Нет. Требования `java-platform` и `container-image` не меняются.

## Impact

- Новые файлы в корне и в `.mvn/`; правки `README.md`.
- При первом запуске wrapper скачивает дистрибутив Maven, поэтому нужен доступ к Maven Central.
- JDK по-прежнему устанавливается отдельно.
- Код приложения, `pom.xml` и `Dockerfile` не меняются.
