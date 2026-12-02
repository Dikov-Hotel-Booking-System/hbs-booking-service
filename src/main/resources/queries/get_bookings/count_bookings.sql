select count(*) -- not null
from bookings
where user_id = :user_id
