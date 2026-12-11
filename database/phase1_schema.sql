-- Phase 1 shared authentication account schema.
-- Run against the existing nithesh database after taking a backup.
-- If LoginDetiles already contains data, review the ALTER statements first.

CREATE TABLE IF NOT EXISTS LoginDetiles (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NULL,
    phone_no VARCHAR(20) NOT NULL,
    password VARCHAR(100) NULL,
    role VARCHAR(30) NOT NULL DEFAULT 'ROLE_STUDENT',
    registered BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT uk_logindetiles_phone UNIQUE (phone_no)
);

-- For an existing table, apply the equivalent column changes manually if needed:
-- ALTER TABLE LoginDetiles MODIFY phone_no VARCHAR(20) NOT NULL;
-- ALTER TABLE LoginDetiles ADD COLUMN role VARCHAR(30) NOT NULL DEFAULT 'ROLE_STUDENT';
-- ALTER TABLE LoginDetiles ADD COLUMN registered BOOLEAN NOT NULL DEFAULT FALSE;
-- ALTER TABLE LoginDetiles MODIFY password VARCHAR(100) NULL;
-- ALTER TABLE LoginDetiles ADD CONSTRAINT uk_logindetiles_phone UNIQUE (phone_no);
