-- Drop dependent constraints and indexes
ALTER TABLE orders DROP CONSTRAINT fk_orders_holds;
ALTER TABLE holds DROP CONSTRAINT PK__holds__A05B7B86B5544D69;
DROP INDEX ux_holds_session_offer_active ON holds;

-- Alter column length
ALTER TABLE holds ALTER COLUMN hold_id VARCHAR(50) NOT NULL;
ALTER TABLE orders ALTER COLUMN hold_id VARCHAR(50) NOT NULL;

-- Recreate constraints and indexes
ALTER TABLE holds ADD CONSTRAINT PK__holds__A05B7B86B5544D69 PRIMARY KEY (hold_id);
ALTER TABLE orders ADD CONSTRAINT fk_orders_holds FOREIGN KEY (hold_id) REFERENCES holds(hold_id);
CREATE UNIQUE INDEX ux_holds_session_offer_active ON holds(session_id, offer_id) WHERE status = 'ACTIVE';