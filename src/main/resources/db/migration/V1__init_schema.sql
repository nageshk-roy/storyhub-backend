CREATE TABLE users (
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(255),
 email VARCHAR(255) UNIQUE,
 password VARCHAR(255),
 role VARCHAR(50),
 enabled BOOLEAN,
 blocked BOOLEAN,
 verification_token VARCHAR(255),
 created_at TIMESTAMP,
 updated_at TIMESTAMP
);

CREATE TABLE posts (
 id BIGINT AUTO_INCREMENT PRIMARY KEY,
 title VARCHAR(255),
 content TEXT,
 views INT,
 deleted BOOLEAN,
 author_id BIGINT,
 created_at TIMESTAMP,
 updated_at TIMESTAMP
);