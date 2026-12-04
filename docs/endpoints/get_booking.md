# 🌐 Получение бронирования по идентификатору

> Возвращает данные одного бронирования текущего пользователя.

---

## 📘 OpenAPI

```openapi errors=BOOKING_NOT_FOUND
getBooking
```

---

## 🔁 Последовательность вызовов

```mermaid
sequenceDiagram
    actor User as Пользователь
    participant API as BookingController
    participant Service as GetBookingService
    participant DB as PostgreSQL
    User ->> API: GET /api/booking/{id}
    API ->> Service: getBooking(userId, id)
    Service ->> DB: Найти бронь пользователя по идентификатору
    alt Бронь пользователя найдена
        DB -->> Service: Данные бронирования
        Service -->> API: Бронирование
        API -->> User: 200 OK
    else Бронь пользователя отсутствует
        DB -->> Service: Пустой результат
        Service -->> API: Ошибка 1002
        API -->> User: 404 Not Found
    end
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT и роль `USER`. Контроллер получает владельца из проверенного `sub` через `@UserId`. Идентификатор брони из пути должен быть положительным целым числом.
2. Репозиторий ищет запись по идентификаторам брони и владельца.

   ```sql
   select id,         -- not null
          room_id,    -- not null
          start_date, -- not null
          end_date,   -- not null
          status      -- not null
   from bookings
   where id = :id
     and user_id = :user_id
   ```

3. Маппер преобразует найденную запись в ответ. Для чужой или отсутствующей брони контроллер возвращает `404 Not Found` с кодом `1002`.
