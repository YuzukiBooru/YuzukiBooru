CREATE TABLE users (
    id            BIGSERIAL PRIMARY KEY,
    handle        TEXT NOT NULL CHECK (handle ~ '^[a-z0-9_]{3,20}$'),
    display_name  TEXT NOT NULL,
    password_hash TEXT NOT NULL,
    icon          TEXT,
    permissions   TEXT[] NOT NULL DEFAULT ARRAY['upload-image']
                  CHECK (permissions <@ ARRAY['upload-image']),
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE UNIQUE INDEX users_handle_lower_idx ON users (lower(handle));