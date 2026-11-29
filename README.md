# 🚀 Hbs-booking-service

> Пользователи и бронирования отелей

---

## 📌 Описание

Сервис отвечает за данные пользователей и их бронирования.

---

## 📘 Документация по процессам

- ### [GitHub Flow](docs/github_flow.md)
- ### [База данных](docs/database/index.md)

---

## 🛠️ Стек технологий

- ☕ Java 21 (язык разработки)
- 🌱 Spring Boot 4.1.2 и Spring Web MVC (основа приложения)
- 🐘 PostgreSQL, Spring Data JPA и Liquibase (работа с базой данных и миграции)
- 🔐 Spring Security OAuth2 Resource Server (зависимости для работы с JWT)
- ✅ Bean Validation (валидация данных)
- 🔎 Spring Cloud 2025.1.4 и Eureka Discovery Client (регистрация сервисов)
- 🐘 Gradle 9.5.1 с Kotlin DSL (сборка)
- 🐳 Docker и GitHub Actions (сборка образа и CI)

---

## 🚀 Локальный запуск

1. Установить JDK 21, запустить PostgreSQL и создать базу для бронирований. Запустить [Eureka](https://github.com/Dikov-Hotel-Booking-System/hbs-eureka-server).
2. Создать `config/application.yaml` в корне проекта и подставить свои параметры подключения.

   | Параметр | Где взять |
   |----------|-----------|
   | `<db_url>` | JDBC-адрес базы PostgreSQL, например `jdbc:postgresql://localhost:5432/hbs_booking` |
   | `<db_username>` | Имя пользователя PostgreSQL с доступом к базе |
   | `<db_password>` | Пароль этого пользователя PostgreSQL |

   ```yaml
   spring:
     datasource:
       url: "<db_url>"
       username: "<db_username>"
       password: "<db_password>"
   ```

3. Выполнить команду из корня проекта.

   ```powershell
   .\gradlew.bat bootRun
   ```

---

## 🔗 Полезные ссылки

| Ссылка | Примечание |
|--------|------------|
| [Репозиторий](https://github.com/Dikov-Hotel-Booking-System/hbs-booking-service) | Исходный код сервиса |
| [GitHub Actions](https://github.com/Dikov-Hotel-Booking-System/hbs-booking-service/actions) | Запуски CI |
