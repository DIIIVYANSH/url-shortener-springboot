CREATE TABLE url_mapping (
                             id BIGINT PRIMARY KEY AUTO_INCREMENT,
                             original_url VARCHAR(2048) NOT NULL,
                             short_code VARCHAR(50) NOT NULL UNIQUE,
                             created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
