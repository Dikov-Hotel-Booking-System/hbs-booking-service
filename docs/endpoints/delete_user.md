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
    Service ->> DB: Заблокировать строку пользователя
    alt Пользователь не найден
        DB -->> Service: Пустой результат
        Service -->> API: Ошибка 1006
        API -->> Admin: 404 Not Found
    else Пользователь найден
        DB -->> Service: Идентификатор пользователя
        Service ->> DB: Удалить пользователя при отсутствии бронирований
        alt Пользователь удалён
            DB -->> Service: Удалена одна строка
            Service -->> API: Успех
            API -->> Admin: 204 No Content
        else У пользователя есть бронирования
            DB -->> Service: Удалено ноль строк
            Service -->> API: Ошибка 1007
            API -->> Admin: 409 Conflict
        end
    end
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT, роль `ADMIN` и положительный параметр `id`.
2. Репозиторий блокирует строку пользователя до конца транзакции. Если строка отсутствует, сервис возвращает `404 Not Found` с кодом `1006`.

   ```sql
   select id -- not null
   from users
   where id = :id
   for update
   ```

3. Репозиторий удаляет пользователя, если у него нет бронирований. Новое бронирование для этой учётной записи ждёт освобождения блокировки при проверке внешнего ключа `fk_bookings_users`.

   ```sql
   delete from users
   where id = :id
     and not exists (
         select 1
         from bookings
         where user_id = :id
     )
   ```

4. Если PostgreSQL удалил строку, контроллер возвращает `204 No Content`. Если у пользователя есть бронирования, сервис возвращает `409 Conflict` с кодом `1007`.
