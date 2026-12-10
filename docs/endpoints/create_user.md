# 🌐 Создание пользователя

> Администратор создаёт учётную запись с ролью `USER` или `ADMIN`.

---

## 📘 OpenAPI

```openapi status=201 errors=USERNAME_ALREADY_EXISTS
createUser
```

---

## 🔁 Последовательность вызовов

```mermaid
sequenceDiagram
    actor Admin as Администратор
    participant API as UserController
    participant Service as CreateUserService
    participant DB as PostgreSQL
    Admin ->> API: POST /api/user
    API ->> Service: createUser(request)
    Service ->> Service: Вычислить хэш пароля
    Service ->> DB: Взять блокировку по логину
    Service ->> DB: Вставить пользователя
    alt Логин свободен
        DB -->> Service: Идентификатор, логин, роль
        Service -->> API: Данные созданного пользователя
        API -->> Admin: 201 Created
    else Логин занят
        DB -->> Service: Пустой результат
        Service -->> API: Ошибка 1005
        API -->> Admin: 409 Conflict
    end
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT и роль `ADMIN`. Логин должен содержать непробельный символ и быть длиной до 100 символов. Пароль должен содержать непробельный символ, не менее 6 символов и занимать до 72 байт в UTF-8. Роль обязательна.
2. Сервис вычисляет хэш пароля BCrypt. `LockUsernameRepository` берёт блокировку по логину до конца транзакции. Создание и обновление пользователя используют одинаковый ключ блокировки для одного логина.

   ```sql
   select 1 as acquired -- not null
   from pg_advisory_xact_lock(hashtextextended(:username, 0))
   ```

3. Репозиторий сохраняет логин, хэш и роль. При совпадении логина с существующей записью PostgreSQL пропускает вставку и сервис возвращает `409 Conflict` с кодом `1005`.

   ```sql
   insert into users (username, password, role)
   values (:username, :password_hash, :role)
   on conflict on constraint uq_users_username do nothing
   returning id,       -- not null
             username, -- not null
             role      -- not null
   ```

4. Контроллер возвращает идентификатор, логин и роль со статусом `201 Created`.
