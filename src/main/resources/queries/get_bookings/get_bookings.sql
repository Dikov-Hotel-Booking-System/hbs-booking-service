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
