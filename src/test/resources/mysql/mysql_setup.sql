CREATE DATABASE IF NOT EXISTS apiframework;
USE apiframework;

CREATE TABLE IF NOT EXISTS place_details (
    place_id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(500),
    language VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- sample data
-- INSERT INTO place_details(place_id, name, address, language)
-- VALUES ('sample_place_id', 'AAhouse', 'World cross center', 'English');
