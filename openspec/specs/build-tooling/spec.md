# build-tooling Specification

## Purpose
Сборка проекта через Maven Wrapper с закреплённой версией Maven.

## Requirements

### Requirement: Maven Wrapper
Проект SHALL содержать Maven Wrapper (`mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`), позволяющий собрать проект без установленного Maven. Бинарные файлы wrapper MUST NOT храниться в репозитории.

#### Scenario: Build without installed Maven
- **WHEN** на машине с JDK 25, без Maven и с доступом к Maven Central выполняется `./mvnw clean verify`
- **THEN** сборка и тесты завершаются успешно

### Requirement: Pinned Maven version
Wrapper MUST использовать Maven 3.9.16 независимо от версии, установленной в системе, и SHALL проверять контрольную сумму скачанного дистрибутива.

#### Scenario: Version check
- **WHEN** выполняется `./mvnw -v`
- **THEN** выводится Apache Maven 3.9.16

#### Scenario: Checksum mismatch
- **WHEN** контрольная сумма скачанного дистрибутива не совпадает с заданной
- **THEN** wrapper завершается с ошибкой и не запускает сборку
