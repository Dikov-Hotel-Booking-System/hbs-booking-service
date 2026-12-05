insert into users (username, password, role)
values (:username, :password_hash, :role)
on conflict on constraint uq_users_username do nothing
returning id,       -- not null
          username, -- not null
          role      -- not null
