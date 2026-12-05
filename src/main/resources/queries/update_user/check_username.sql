select exists (
           select 1
           from users
           where id = :id
       ) and exists (
           select 1
           from users
           where username = :username
             and id <> :id
       ) as username_taken -- not null
