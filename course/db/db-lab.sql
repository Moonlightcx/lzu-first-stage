-- 第一周数据库实验：account / buyer / seller / sku_stock
-- MySQL 8

CREATE DATABASE IF NOT EXISTS mall_user DEFAULT CHARACTER SET utf8mb4;
USE mall_user;

DROP TABLE IF EXISTS sku_stock;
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
    version INT DEFAULT 0,
    UNIQUE KEY uk_account (account),
    UNIQUE KEY uk_phone (phone)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE buyer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL,
    name VARCHAR(64),
    phone VARCHAR(32),
    status TINYINT NOT NULL DEFAULT 1,
    cooperation_status INT DEFAULT 1,
    created_at BIGINT,
    updated_at BIGINT,
    version INT DEFAULT 0,
    UNIQUE KEY uk_buyer_account (account_id),
    KEY idx_buyer_status_created (status, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE seller (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL,
    name VARCHAR(64),
    phone VARCHAR(32),
    shop_name VARCHAR(128),
    status TINYINT NOT NULL DEFAULT 1,
    created_at BIGINT,
    updated_at BIGINT,
    version INT DEFAULT 0,
    UNIQUE KEY uk_seller_account (account_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE sku_stock (
    sku_id BIGINT PRIMARY KEY,
    stock INT NOT NULL,
    updated_at BIGINT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO account (id, account, password_hash, name, phone, status, role, created_at, updated_at, version) VALUES
(1, 'buyer01', 'x', '张三', '13800000001', 1, 'BUYER', 1710000001000, 1710000001000, 0),
(2, 'buyer02', 'x', '李四', '13800000002', 0, 'BUYER', 1710000002000, 1710000002000, 0),
(3, 'seller01', 'x', '王五', '13800000003', 1, 'SELLER', 1710000003000, 1710000003000, 0);

INSERT INTO buyer (id, account_id, name, phone, status, cooperation_status, created_at, updated_at, version) VALUES
(1, 1, '张三', '13800000001', 1, 1, 1710000001000, 1710000001000, 0),
(2, 2, '李四', '13800000002', 0, 1, 1710000002000, 1710000002000, 0);

INSERT INTO seller (id, account_id, name, phone, shop_name, status, created_at, updated_at, version) VALUES
(1, 3, '王五', '13800000003', '王五小店', 1, 1710000003000, 1710000003000, 0);

INSERT INTO sku_stock (sku_id, stock, updated_at) VALUES
(1, 1, 1710000000000),
(2, 10, 1710000000000);
