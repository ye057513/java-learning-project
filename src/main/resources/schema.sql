CREATE TABLE IF NOT EXISTS student (
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50)  NOT NULL,
    age  INT          NOT NULL,
    email VARCHAR(100),
    password VARCHAR(255) DEFAULT '123456',
    role VARCHAR(20) DEFAULT 'USER'
);
INSERT INTO student (name, age, email, password, role) VALUES
    ('admin', 30, 'admin@example.com', 'admin123', 'ADMIN'),
    ('alice', 20, 'alice@example.com', 'alice123', 'USER');
