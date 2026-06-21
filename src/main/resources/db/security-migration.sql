CREATE TABLE IF NOT EXISTS admin (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(30) NOT NULL DEFAULT 'ADMIN',
    PRIMARY KEY (id),
    UNIQUE KEY uk_admin_username (username)
);

SET @role_column_exists = (
    SELECT COUNT(*)
    FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE()
      AND TABLE_NAME = 'admin'
      AND COLUMN_NAME = 'role'
);

SET @role_column_sql = IF(
    @role_column_exists = 0,
    'ALTER TABLE admin ADD COLUMN role VARCHAR(30) NOT NULL DEFAULT ''ADMIN''',
    'SELECT ''admin.role already exists'''
);

PREPARE role_column_stmt FROM @role_column_sql;
EXECUTE role_column_stmt;
DEALLOCATE PREPARE role_column_stmt;
