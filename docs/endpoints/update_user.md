# 🌐 Обновление пользователя

> Администратор меняет логин, пароль или роль пользователя по его идентификатору.

---

## 📘 OpenAPI

```openapi errors=USER_UPDATE_FIELDS_REQUIRED,USER_NOT_FOUND,USERNAME_ALREADY_EXISTS
updateUser
```

---

## 🔁 Последовательность вызовов

```mermaid
sequenceDiagram
    actor Admin as Администратор
    participant API as UserController
    participant Service as UpdateUserService
    participant DB as PostgreSQL
    Admin ->> API: PATCH /api/user
    API ->> Service: updateUser(request)
    break Поля обновления отсутствуют
        Service -->> API: Ошибка 1008
        API -->> Admin: 400 Bad Request
    end
    opt Передан логин
        Service ->> DB: Взять блокировку по логину
        Service ->> DB: Проверить занятость логина
        DB -->> Service: Результат проверки
    end
    alt Логин занят другим пользователем
        Service -->> API: Ошибка 1005
        API -->> Admin: 409 Conflict
    else Можно продолжить обновление
        Service ->> DB: Обновить указанные поля пользователя
        alt Пользователь обновлён
            DB -->> Service: Идентификатор, логин, роль
            Service -->> API: Данные пользователя
            API -->> Admin: 200 OK
        else Пользователь не найден
            DB -->> Service: Пустой результат
            Service -->> API: Ошибка 1006
            API -->> Admin: 404 Not Found
        end
    end
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT, роль `ADMIN` и поля запроса. `id` должен быть положительным. Логин должен содержать непробельный символ и быть длиной до 100 символов. Пароль должен содержать непробельный символ, не менее 6 символов и занимать до 72 байт в UTF-8. Допустимые роли — `USER` и `ADMIN`.
2. Сервис проверяет, что передан хотя бы один из параметров `username`, `password` или `role`. Если все три отсутствуют или равны `null`, сервис отвечает `400 Bad Request` с кодом `1008`. Если передан пароль, сервис вычисляет хэш BCrypt.
3. Если передан логин, `LockUsernameRepository` берёт блокировку по нему до конца транзакции. Параллельные запросы на тот же логин ждут освобождения ключа. Создание пользователя использует ту же блокировку.

   ```sql
   select 1 as acquired -- not null
   from pg_advisory_xact_lock(hashtextextended(:username, 0))
   ```

4. При переданном логине репозиторий проверяет, существует ли обновляемый пользователь и занят ли логин другой записью. При конфликте сервис отвечает `409 Conflict` с кодом `1005`.

   ```sql
   select exists (
              select 1
              from users
              where id = :id
          ) and exists (
              select 1
              from users
              where username = :username
                and id <> :id
          ) as username_taken -- not null
   ```

5. Репозиторий обновляет переданные поля. Для пропущенных полей и полей со значением `null` сохраняются прежние значения.

   ```sql
   update users
   set username = coalesce(:username, username),
       password = coalesce(:password_hash, password),
       role = coalesce(:role, role)
   where id = :id
   returning id,       -- not null
             username, -- not null
             role      -- not null
   ```

6. Если обновление не вернуло строку, сервис отвечает `404 Not Found` с кодом `1006`.
7. Контроллер возвращает идентификатор, логин и роль со статусом `200 OK`.
