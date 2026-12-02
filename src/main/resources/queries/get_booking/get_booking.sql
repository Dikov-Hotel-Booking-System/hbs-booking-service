select id,         -- not null
       room_id,    -- not null
       start_date, -- not null
       end_date,   -- not null
       status      -- not null
from bookings
where id = :id
  and user_id = :user_id
