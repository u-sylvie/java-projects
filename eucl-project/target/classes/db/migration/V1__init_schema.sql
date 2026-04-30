CREATE TABLE IF NOT EXISTS roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    names VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(255) NOT NULL UNIQUE,
    national_id VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS meters (
    id BIGSERIAL PRIMARY KEY,
    meter_number VARCHAR(6) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_meter_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS purchased_tokens (
    id BIGSERIAL PRIMARY KEY,
    meter_number VARCHAR(6) NOT NULL,
    token VARCHAR(16) NOT NULL UNIQUE,
    token_status VARCHAR(20) NOT NULL CHECK (token_status IN ('USED','NEW','EXPIRED')),
    token_value_days BIGINT NOT NULL,
    purchased_date TIMESTAMP NOT NULL,
    amount BIGINT NOT NULL,
    expires_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS notifications (
    id BIGSERIAL PRIMARY KEY,
    meter_number VARCHAR(6) NOT NULL,
    message VARCHAR(500) NOT NULL,
    issued_date TIMESTAMP NOT NULL,
    sent BOOLEAN NOT NULL DEFAULT FALSE
);

INSERT INTO roles(name) VALUES ('ROLE_ADMIN') ON CONFLICT (name) DO NOTHING;
INSERT INTO roles(name) VALUES ('ROLE_CUSTOMER') ON CONFLICT (name) DO NOTHING;

DROP PROCEDURE IF EXISTS sp_generate_expiring_token_notifications;
CREATE OR REPLACE PROCEDURE sp_generate_expiring_token_notifications()
LANGUAGE SQL
AS $$
    INSERT INTO notifications(meter_number, message, issued_date, sent)
    SELECT pt.meter_number,
           CONCAT('Dear ', u.names, ', REG is pleased to remind you that the token in the ', pt.meter_number,
                  ' is going to expire in 5 hours. Please purchase a new token.'),
           NOW(),
           FALSE
    FROM purchased_tokens pt
    JOIN meters m ON m.meter_number = pt.meter_number
    JOIN users u ON u.id = m.user_id
    WHERE pt.token_status = 'NEW'
      AND pt.expires_at BETWEEN NOW() AND (NOW() + INTERVAL '5 hours')
      AND NOT EXISTS (
          SELECT 1
          FROM notifications n
          WHERE n.meter_number = pt.meter_number
            AND n.message LIKE CONCAT('%', pt.meter_number, '%')
            AND n.issued_date > (NOW() - INTERVAL '5 hours')
      );
$$;
