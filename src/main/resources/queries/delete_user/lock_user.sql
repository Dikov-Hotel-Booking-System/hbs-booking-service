select id -- not null
from users
where id = :id
for update
