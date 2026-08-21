-- CampusFlow schema extension. This file contains no sample credentials or personal data.
CREATE TABLE IF NOT EXISTS venue (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(200) NOT NULL,
    capacity INT NOT NULL,
    facilities VARCHAR(500),
    open_time TIME,
    close_time TIME,
    status TINYINT NOT NULL DEFAULT 1,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_venue_status (status),
    KEY idx_venue_location (location)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
