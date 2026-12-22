# java-platform Specification

## Purpose
TBD - created by syncing change add-dockerfile. Update Purpose after archive.

## Requirements

### Requirement: Java 25 project target
Проект MUST компилироваться под Java 25, а его тесты SHALL проходить.

#### Scenario: Build and tests
- **WHEN** выполняется `mvn clean verify` на JDK 25
- **THEN** сборка и тесты завершаются успешно

#### Scenario: Bytecode version
- **WHEN** проверяется class-файл приложения после сборки
- **THEN** его major version равен 69
