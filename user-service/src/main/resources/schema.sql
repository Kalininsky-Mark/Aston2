CREATE TABLE IF NOT EXISTS public.users (
    id        BIGSERIAL PRIMARY KEY,
    name      VARCHAR(255),
    email     VARCHAR(255),
    age       INT,
    created_at TIMESTAMP
);