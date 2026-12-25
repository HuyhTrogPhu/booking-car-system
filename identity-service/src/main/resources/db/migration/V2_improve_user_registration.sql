-- =========================================================
-- V2: Improve identity user registration
-- Database: MySQL
-- =========================================================

-- Tạm tắt safe update mode (tránh lỗi 1175 trên Workbench)
SET @old_safe_updates = @@SQL_SAFE_UPDATES;
SET SQL_SAFE_UPDATES = 0;


-- 1. Add phone number to central user table
ALTER TABLE `user`
    ADD COLUMN phone_number VARCHAR(20) NULL;


-- 2. Migrate and normalize phone numbers from profiles
--    Priority: customer -> driver -> admin. Empty strings become NULL.
UPDATE `user` u
    LEFT JOIN admin a
    ON a.user_id = u.id
    LEFT JOIN customer c
    ON c.user_id = u.id
    LEFT JOIN driver d
    ON d.user_id = u.id
SET u.phone_number = COALESCE(
        NULLIF(TRIM(c.phone_number), ''),
        NULLIF(TRIM(d.phone_number), ''),
        NULLIF(TRIM(a.phone_number), '')
                     );


-- 3. Normalize usernames and emails
UPDATE `user`
SET username = LOWER(TRIM(username)),
    email    = LOWER(TRIM(email));


-- 4. Normalize role names
UPDATE role
SET role = UPPER(TRIM(role));


-- 5. Change username/email data types
--    phone_number stays NULL: not every user has a phone number
ALTER TABLE `user`
    MODIFY COLUMN username VARCHAR(100) NOT NULL,
    MODIFY COLUMN email VARCHAR(254) NOT NULL;


-- 6. Ensure role name is stored consistently
ALTER TABLE role
    MODIFY COLUMN role VARCHAR(20) NOT NULL;


-- 7. Unique username, email, phone number
CREATE UNIQUE INDEX uq_user_username
    ON `user` (username);

CREATE UNIQUE INDEX uq_user_email
    ON `user` (email);

CREATE UNIQUE INDEX uq_user_phone
    ON `user` (phone_number);


-- 8. Unique role name
CREATE UNIQUE INDEX uq_role_name
    ON role (role);


-- 9. One customer profile and one driver profile per user
CREATE UNIQUE INDEX uq_customer_user
    ON customer (user_id);

CREATE UNIQUE INDEX uq_driver_user
    ON driver (user_id);


-- 10. Unique driver's license
CREATE UNIQUE INDEX uq_driver_license
    ON driver (license_number);


-- 11. Ensure standard roles exist
INSERT INTO role (role)
VALUES ('ADMIN'),
       ('DRIVER'),
       ('CUSTOMER')
ON DUPLICATE KEY UPDATE role = role;


-- Khôi phục safe update mode
SET SQL_SAFE_UPDATES = @old_safe_updates;

