-- Reference schema for the optional MySQL profile.
-- Hibernate creates these tables automatically; do not run this manually.
CREATE DATABASE IF NOT EXISTS campusfix;
USE campusfix;

CREATE TABLE accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(50) NOT NULL,
    username VARCHAR(24) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(10) NOT NULL
);

CREATE TABLE tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(60) NOT NULL,
    location VARCHAR(60) NOT NULL,
    description VARCHAR(250) NOT NULL,
    status VARCHAR(10) NOT NULL,
    submitted_at DATETIME(6) NOT NULL,
    resolved_at DATETIME(6),
    reporter_id BIGINT NOT NULL,
    resolver_id BIGINT,
    FOREIGN KEY (reporter_id) REFERENCES accounts(id),
    FOREIGN KEY (resolver_id) REFERENCES accounts(id)
);
