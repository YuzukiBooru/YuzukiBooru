PostgreSQL を想定。

### User
```sql
CREATE TABLE users (
	id            BIGSERIAL PRIMARY KEY,
	handle        TEXT NOT NULL,
	display_name  TEXT NOT NULL,
	password_hash TEXT NOT NULL,          -- bcrypt (パスワード最大72文字のため)
	icon          TEXT,                   -- iconのurl
	permissions   TEXT[] NOT NULL DEFAULT ARRAY['upload-image']
	              CHECK (permissions <@ ARRAY['upload-image']), -- 無い場合 /upload は403
	created_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
	updated_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);
-- handleは大文字小文字を区別せず一意 (/login, /register の409)
CREATE UNIQUE INDEX users_handle_lower_idx ON users (lower(handle));
```

### Session
```sql
CREATE TABLE sessions (
	token_hash BYTEA PRIMARY KEY,         -- sha256(cookieのtoken)。生tokenは保存しない
	user_id    BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
	created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
	expires_at TIMESTAMPTZ NOT NULL       -- created_at + 30日 (Max-Age=2592000)
);
CREATE INDEX sessions_user_id_idx ON sessions (user_id);
```

### API Key
```sql
CREATE TABLE api_keys (
	id          TEXT PRIMARY KEY,         -- 鍵識別用ID (レスポンスの id)
	user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
	name        TEXT NOT NULL,
	key_hash    BYTEA NOT NULL UNIQUE,    -- sha256("yb-...")。生キーは発行時のみ返す
	permissions TEXT[] NOT NULL CHECK (permissions <@ ARRAY['upload-image']),
	created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX api_keys_user_id_idx ON api_keys (user_id);
```

### Image
```sql
CREATE TABLE posts (
	id               BIGSERIAL PRIMARY KEY,
	uploader_id      BIGINT REFERENCES users(id) ON DELETE SET NULL, -- アカウント削除後も画像は残す
	sha256           BYTEA NOT NULL UNIQUE, -- 重複判定 (409)
	rating           CHAR(1) NOT NULL CHECK (rating IN ('g', 's', 'e')),
	source           TEXT,
	raw_path         TEXT NOT NULL,         -- urlはパスから組み立てる
	raw_width        INT NOT NULL,
	raw_height       INT NOT NULL,
	preview_path     TEXT NOT NULL,
	preview_width    INT NOT NULL,
	preview_height   INT NOT NULL,
	thumbnail_path   TEXT NOT NULL,
	thumbnail_width  INT NOT NULL,
	thumbnail_height INT NOT NULL,
	created_at       TIMESTAMPTZ NOT NULL DEFAULT now(),
	updated_at       TIMESTAMPTZ NOT NULL DEFAULT now() -- tags, rating, source 更新時に更新
);
CREATE INDEX posts_rating_id_idx ON posts (rating, id);
```

### Tags
```sql
CREATE TABLE tags (
	id    BIGSERIAL PRIMARY KEY,
	name  TEXT NOT NULL UNIQUE CHECK (name ~ '^[a-z0-9_()]+$'), -- 小文字で保存
	count INT NOT NULL DEFAULT 0          -- 使用画像数 (/tags の並び替え用)
);
CREATE INDEX tags_name_prefix_idx ON tags (name text_pattern_ops); -- 前方一致 (LIKE 'q%')

CREATE TABLE post_tags (
	post_id BIGINT NOT NULL REFERENCES posts(id) ON DELETE CASCADE,
	tag_id  BIGINT NOT NULL REFERENCES tags(id) ON DELETE CASCADE,
	PRIMARY KEY (post_id, tag_id)
);
CREATE INDEX post_tags_tag_id_idx ON post_tags (tag_id, post_id); -- タグAND検索用
```
