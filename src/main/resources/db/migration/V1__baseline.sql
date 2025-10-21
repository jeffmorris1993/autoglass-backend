CREATE TABLE sessions (
                          session_id     VARCHAR(36) PRIMARY KEY,
                          user_ref       VARCHAR(128) NULL,
                          timezone       VARCHAR(64) NULL,
                          current_state  VARCHAR(32) NOT NULL,
                          created_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                          updated_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);
CREATE INDEX ix_sessions_user_ref_created ON sessions(user_ref, created_at);

CREATE TABLE intakes (
                         session_id     VARCHAR(36) PRIMARY KEY,
                         zip            VARCHAR(16),
                         vehicle_json   NVARCHAR(MAX),
                         glass_position VARCHAR(8),
                         damage_type    VARCHAR(16),
                         damage_length  INT,
                         image_url      NVARCHAR(1024),
                         CONSTRAINT fk_intakes_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);

CREATE TABLE offers (
                        offer_id       VARCHAR(40) PRIMARY KEY,
                        session_id     VARCHAR(36) NOT NULL,
                        snapshot_json  NVARCHAR(MAX) NOT NULL,
                        created_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                        CONSTRAINT fk_offers_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);
CREATE INDEX ix_offers_session ON offers(session_id);

CREATE TABLE holds (
                       hold_id        VARCHAR(50) PRIMARY KEY,
                       session_id     VARCHAR(36) NOT NULL,
                       offer_id       VARCHAR(40) NOT NULL,
                       expires_at     DATETIME2 NOT NULL,
                       status         VARCHAR(16) NOT NULL,
                       summary_json   NVARCHAR(MAX) NOT NULL,
                       CONSTRAINT fk_holds_offers FOREIGN KEY (offer_id) REFERENCES offers(offer_id),
                       CONSTRAINT fk_holds_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);
CREATE INDEX ix_holds_session_status ON holds(session_id, status);
CREATE INDEX ix_holds_expires ON holds(expires_at);
-- One ACTIVE hold per (session, offer)
CREATE UNIQUE INDEX ux_holds_session_offer_active ON holds(session_id, offer_id) WHERE status = 'ACTIVE';

CREATE TABLE orders (
                        order_id       VARCHAR(40) PRIMARY KEY,
                        session_id     VARCHAR(36) NOT NULL,
                        hold_id        VARCHAR(50) NOT NULL,
                        final_price    DECIMAL(10,2) NOT NULL,
                        window_start   DATETIME2 NOT NULL,
                        window_end     DATETIME2 NOT NULL,
                        tech_json      NVARCHAR(MAX) NULL,
                        status         VARCHAR(16) NOT NULL,
                        created_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                        CONSTRAINT fk_orders_holds FOREIGN KEY (hold_id) REFERENCES holds(hold_id),
                        CONSTRAINT fk_orders_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);
CREATE UNIQUE INDEX uq_orders_hold ON orders(hold_id);
CREATE INDEX ix_orders_status_window ON orders(status, window_start);

CREATE TABLE payments (
                          payment_intent_id VARCHAR(64) PRIMARY KEY,
                          order_id          VARCHAR(40) NULL,
                          amount            DECIMAL(10,2) NOT NULL,
                          currency          VARCHAR(8) NOT NULL,
                          status            VARCHAR(24) NOT NULL,
                          acp_payload_json  NVARCHAR(MAX) NULL,
                          updated_at        DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                          CONSTRAINT fk_payments_orders FOREIGN KEY (order_id) REFERENCES orders(order_id)
);
CREATE INDEX ix_payments_status_updated ON payments(status, updated_at);
CREATE INDEX ix_payments_order ON payments(order_id);

CREATE TABLE events (
                        id             BIGINT IDENTITY PRIMARY KEY,
                        type           VARCHAR(64) NOT NULL,
                        subject_id     VARCHAR(64) NOT NULL,
                        payload_json   NVARCHAR(MAX) NOT NULL,
                        created_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);
CREATE INDEX ix_events_subject_created ON events(subject_id, created_at);

CREATE TABLE idempotency_keys (
                                  id            BIGINT IDENTITY PRIMARY KEY,
                                  route         VARCHAR(120) NOT NULL,
                                  key_hash       VARCHAR(128) NOT NULL,
                                  response_hash VARCHAR(128) NULL,
                                  created_at    DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                                  expires_at    DATETIME2 NOT NULL
);
ALTER TABLE idempotency_keys ADD CONSTRAINT uc_idem_route_key UNIQUE(route, key_hash);
CREATE INDEX ix_idem_expires ON idempotency_keys(expires_at);

CREATE TABLE media_assets (
                              asset_id     VARCHAR(40) PRIMARY KEY,
                              session_id   VARCHAR(36) NOT NULL,
                              purpose      VARCHAR(16) NOT NULL,
                              s3_key       VARCHAR(512) NOT NULL,
                              content_type VARCHAR(128) NULL,
                              created_at   DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                              CONSTRAINT fk_media_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);
CREATE INDEX ix_media_session_purpose ON media_assets(session_id, purpose);

CREATE TABLE insurance_checks (
                                  check_id         VARCHAR(40) PRIMARY KEY,
                                  session_id       VARCHAR(36) NOT NULL,
                                  provider         VARCHAR(64) NULL,
                                  policy_last4     VARCHAR(8) NULL,
                                  coverage         VARCHAR(8) NOT NULL,
                                  covered_amount   DECIMAL(10,2) NULL,
                                  customer_owed    DECIMAL(10,2) NULL,
                                  explanations_json NVARCHAR(MAX) NULL,
                                  created_at       DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                                  CONSTRAINT fk_ins_checks_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);
CREATE INDEX ix_ins_checks_session_created ON insurance_checks(session_id, created_at);



