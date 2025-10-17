CREATE TABLE sessions (
                          session_id     VARCHAR(36) PRIMARY KEY,
                          user_ref       VARCHAR(128) NULL,
                          timezone       VARCHAR(64) NULL,
                          current_state  VARCHAR(32) NOT NULL,
                          created_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                          updated_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);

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

CREATE TABLE holds (
                       hold_id        VARCHAR(40) PRIMARY KEY,
                       session_id     VARCHAR(36) NOT NULL,
                       offer_id       VARCHAR(40) NOT NULL,
                       expires_at     DATETIME2 NOT NULL,
                       status         VARCHAR(16) NOT NULL,
                       summary_json   NVARCHAR(MAX) NOT NULL,
                       CONSTRAINT fk_holds_offers FOREIGN KEY (offer_id) REFERENCES offers(offer_id),
                       CONSTRAINT fk_holds_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);

CREATE TABLE orders (
                        order_id       VARCHAR(40) PRIMARY KEY,
                        session_id     VARCHAR(36) NOT NULL,
                        hold_id        VARCHAR(40) NOT NULL,
                        final_price    DECIMAL(10,2) NOT NULL,
                        window_start   DATETIME2 NOT NULL,
                        window_end     DATETIME2 NOT NULL,
                        tech_json      NVARCHAR(MAX) NULL,
                        status         VARCHAR(16) NOT NULL,
                        created_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
                        CONSTRAINT fk_orders_holds FOREIGN KEY (hold_id) REFERENCES holds(hold_id),
                        CONSTRAINT fk_orders_sessions FOREIGN KEY (session_id) REFERENCES sessions(session_id)
);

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

CREATE TABLE events (
                        id             BIGINT IDENTITY PRIMARY KEY,
                        type           VARCHAR(64) NOT NULL,
                        subject_id     VARCHAR(64) NOT NULL,
                        payload_json   NVARCHAR(MAX) NOT NULL,
                        created_at     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);
