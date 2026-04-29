CREATE DATABASE IF NOT EXISTS risk_db;
USE risk_db;

CREATE TABLE IF NOT EXISTS transaction_record (
                                                  id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                                  user_id VARCHAR(32) NOT NULL,
                                                  amount DECIMAL(10,2) NOT NULL,
                                                  transaction_time DATETIME NOT NULL,
                                                  merchant_type VARCHAR(50),
                                                  decision VARCHAR(20),
                                                  reason VARCHAR(200),
                                                  rule_triggered VARCHAR(50),
                                                  create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);