select 1 as acquired -- not null
from pg_advisory_xact_lock(hashtextextended(:username, 0))
