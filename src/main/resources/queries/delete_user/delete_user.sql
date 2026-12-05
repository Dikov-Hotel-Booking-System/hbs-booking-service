delete from users
where id = :id
  and not exists (
      select 1
      from bookings
      where user_id = :id
  )
