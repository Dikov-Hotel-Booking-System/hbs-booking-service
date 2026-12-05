# 🌐 Удаление пользователя

> Администратор удаляет учётную запись без бронирований.

---

## 📘 OpenAPI

```openapi status=204 errors=USER_NOT_FOUND,USER_HAS_BOOKINGS
deleteUser
```

---

## 🔁 Последовательность вызовов

```mermaid
sequenceDiagram
    actor Admin as Администратор
    participant API as UserController
    participant Service as DeleteUserService
    participant DB as PostgreSQL
    Admin ->> API: DELETE /api/user?id=…
    API ->> Service: deleteUser(id)
    Service ->> DB: Удалить пользователя по идентификатору
    alt Пользователь удалён
        DB -->> Service: Удалена одна строка
        Service -->> API: Успех
        API -->> Admin: 204 No Content
    else Пользователь не найден
        DB -->> Service: Удалено ноль строк
        Service -->> API: Ошибка 1006
        API -->> Admin: 404 Not Found
    else У пользователя есть бронирования
        DB -->> Service: Нарушение внешнего ключа
        Service -->> API: Ошибка 1007
        API -->> Admin: 409 Conflict
    end
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT, роль `ADMIN` и положительный параметр `id`.
2. Репозиторий удаляет учётную запись по идентификатору. Внешний ключ `fk_bookings_users` защищает бронирования в любом статусе.

   ```sql
   delete from users
   where id = :id
   ```

3. Если PostgreSQL удалил одну строку, контроллер возвращает `204 No Content`. Если записи нет, сервис возвращает `404 Not Found` с кодом `1006`. Если внешний ключ блокирует удаление, сервис возвращает `409 Conflict` с кодом `1007`.
