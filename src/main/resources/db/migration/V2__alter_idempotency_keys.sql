ALTER TABLE idempotency_keys DROP CONSTRAINT uc_idem_route_key;
ALTER TABLE idempotency_keys DROP COLUMN keyHash;
ALTER TABLE idempotency_keys ADD key_hash VARCHAR(128) NOT NULL;
ALTER TABLE idempotency_keys ADD CONSTRAINT uc_idem_route_key UNIQUE(route, key_hash);