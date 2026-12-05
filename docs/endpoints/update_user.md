# 🌐 Обновление пользователя

> Администратор меняет логин, пароль или роль пользователя по его идентификатору.

---

## 📘 OpenAPI

```openapi errors=USER_NOT_FOUND,USERNAME_ALREADY_EXISTS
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
    Service ->> DB: Обновить указанные поля пользователя
    alt Пользователь обновлён
        DB -->> Service: Идентификатор, логин, роль
        Service -->> API: Данные пользователя
        API -->> Admin: 200 OK
    else Пользователь не найден
        DB -->> Service: Пустой результат
        Service -->> API: Ошибка 1006
        API -->> Admin: 404 Not Found
    else Логин занят
        DB -->> Service: Нарушение уникальности
        Service -->> API: Ошибка 1005
        API -->> Admin: 409 Conflict
    end
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT и роль `ADMIN`. В запросе должны быть положительный `id` и хотя бы одно значение для обновления. Логин должен содержать непробельный символ и быть длиной до 100 символов. Пароль должен содержать непробельный символ, не менее 6 символов и занимать до 72 байт в UTF-8. Допустимые роли — `USER` и `ADMIN`.
2. Сервис вычисляет хэш BCrypt, если передан пароль. Репозиторий обновляет переданные поля. Для пропущенных полей и полей со значением `null` сохраняются прежние значения.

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

3. Если запрос не вернул строку, сервис отвечает `404 Not Found` с кодом `1006`. Если логин занят другим пользователем, PostgreSQL отклоняет обновление и сервис отвечает `409 Conflict` с кодом `1005`.
4. Контроллер возвращает идентификатор, логин и роль со статусом `200 OK`.
