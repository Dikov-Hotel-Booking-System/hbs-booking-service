# 🌐 Получение истории бронирований

> Возвращает бронирования текущего пользователя от новых к старым.

---

## 📘 OpenAPI

```openapi
getBookings
```

---

## 🔁 Последовательность вызовов

```mermaid
sequenceDiagram
    actor User as Пользователь
    participant API as BookingController
    participant Service as GetBookingsService
    participant DB as PostgreSQL
    User ->> API: GET /api/bookings
    API ->> Service: getBookings(userId)
    Service ->> DB: Выбрать бронирования пользователя
    DB -->> Service: Список бронирований
    Service -->> API: История бронирований
    API -->> User: 200 OK
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT и роль `USER`. Контроллер берёт идентификатор пользователя из поля `sub` токена.
2. Репозиторий выбирает бронирования этого пользователя. При одинаковом времени создания выше стоит бронь с большим идентификатором.

   ```sql
   select id,         -- not null
          room_id,    -- not null
          start_date, -- not null
          end_date,   -- not null
          status      -- not null
   from bookings
   where user_id = :user_id
   order by created_at desc, id desc
   ```

3. Маппер преобразует строки в элементы ответа. Если бронирований нет, сервис возвращает пустой список.
