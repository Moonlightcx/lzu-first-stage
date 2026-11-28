DROP TABLE IF EXISTS seller;
DROP TABLE IF EXISTS buyer;
DROP TABLE IF EXISTS account;

CREATE TABLE account (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account VARCHAR(64) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    name VARCHAR(64),
    phone VARCHAR(32),
    status TINYINT NOT NULL DEFAULT 1,
    role VARCHAR(16) NOT NULL,
    created_at BIGINT,
    updated_at BIGINT,
    version INT DEFAULT 0
);

CREATE UNIQUE INDEX uk_account ON account(account);
CREATE UNIQUE INDEX uk_account_phone ON account(phone);

CREATE TABLE buyer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL,
    name VARCHAR(64),
    phone VARCHAR(32),
    status TINYINT NOT NULL DEFAULT 1,
    cooperation_status INT DEFAULT 1,
    created_at BIGINT,
    updated_at BIGINT,
    version INT DEFAULT 0
);

CREATE UNIQUE INDEX uk_buyer_account ON buyer(account_id);

CREATE TABLE seller (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL,
    name VARCHAR(64),
    phone VARCHAR(32),
    shop_name VARCHAR(128),
    status TINYINT NOT NULL DEFAULT 1,
    created_at BIGINT,
    updated_at BIGINT,
    version INT DEFAULT 0
);

CREATE UNIQUE INDEX uk_seller_account ON seller(account_id);
