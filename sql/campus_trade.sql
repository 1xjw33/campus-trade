CREATE DATABASE IF NOT EXISTS campus_trade DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE campus_trade;

-- 用户表
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  username    VARCHAR(20)  NOT NULL UNIQUE,
  password    VARCHAR(64)  NOT NULL,
  avatar      VARCHAR(255),
  create_time DATETIME     DEFAULT CURRENT_TIMESTAMP
);

-- 商品表
DROP TABLE IF EXISTS t_goods;
CREATE TABLE t_goods (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id     BIGINT       NOT NULL,
  title       VARCHAR(100) NOT NULL,
  price       DECIMAL(10,2) NOT NULL,
  cover       VARCHAR(255),
  status      TINYINT      DEFAULT 1 COMMENT '1在售 0下架',
  create_time DATETIME     DEFAULT CURRENT_TIMESTAMP
);

-- 初始用户
INSERT INTO t_user(username, password) VALUES ('admin', '123456');