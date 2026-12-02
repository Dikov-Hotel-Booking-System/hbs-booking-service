# 🌐 Получение истории бронирований

> Возвращает страницу бронирований текущего пользователя от новых к старым.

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
    API ->> Service: getBookings(userId, request)
    Service ->> DB: Получить страницу бронирований пользователя
    DB -->> Service: Строки страницы
    Service ->> DB: Подсчитать бронирования пользователя
    DB -->> Service: Общее число бронирований
    Service -->> API: Бронирования и данные пагинации
    API -->> User: 200 OK
```

---

## 🧠 Алгоритм

1. Booking Service проверяет JWT и роль `USER`. Контроллер получает числовой идентификатор пользователя из проверенного `sub` через `@UserId`.
2. Сервис берёт `page` и `size` из запроса. По умолчанию это страница `0` размером `20`. Сервис вычисляет `limit = size` и `offset = page * size`.
3. Репозиторий выбирает страницу бронирований этого пользователя. При одинаковом времени создания выше стоит бронь с большим идентификатором.

   ```sql
   select id,         -- not null
          room_id,    -- not null
          start_date, -- not null
          end_date,   -- not null
          status      -- not null
   from bookings
   where user_id = :user_id
   order by created_at desc, id desc
   limit :limit
   offset :offset
   ```

4. Маппер преобразует строки в элементы ответа. Репозиторий подсчитывает бронирования того же пользователя в одной транзакции с выборкой страницы.

   ```sql
   select count(*) -- not null
   from bookings
   where user_id = :user_id
   ```

5. Сервис вычисляет число страниц, округляя результат деления общего числа бронирований на `size` вверх, и возвращает записи страницы вместе с данными пагинации.
