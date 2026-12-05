update users
set username = coalesce(:username, username),
    password = coalesce(:password_hash, password),
    role = coalesce(:role, role)
where id = :id
returning id,       -- not null
          username, -- not null
          role      -- not null
