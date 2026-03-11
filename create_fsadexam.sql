-- SQL script to create the `fsadexam` database and optional user/privileges
-- Usage: mysql -u root -p < create_fsadexam.sql

-- 1) Create database
CREATE DATABASE IF NOT EXISTS `fsadexam` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 2) (Optional) Create a dedicated user for this DB and grant privileges
-- Change the password below before using in production
CREATE USER IF NOT EXISTS 'fsad_user'@'localhost' IDENTIFIED BY 'ChangeMe!123';
GRANT ALL PRIVILEGES ON `fsadexam`.* TO 'fsad_user'@'localhost';
FLUSH PRIVILEGES;

-- 3) Optional: create the `services` table schema that matches the Service entity
-- Note: Hibernate's `hbm2ddl.auto=update` will create/update schema automatically,
-- so this block is provided only if you prefer to create the table manually.
CREATE TABLE IF NOT EXISTS `services` (
  `id` BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  `name` VARCHAR(255),
  `date` DATE,
  `status` VARCHAR(50),
  `description` VARCHAR(500)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
