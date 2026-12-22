CREATE TABLE IF NOT EXISTS installs (
  id TEXT PRIMARY KEY,
  v TEXT NOT NULL,
  fw TEXT NOT NULL,
  model TEXT NOT NULL,
  first_seen INTEGER NOT NULL,
  last_seen INTEGER NOT NULL
);
CREATE INDEX IF NOT EXISTS installs_last_seen ON installs (last_seen);
