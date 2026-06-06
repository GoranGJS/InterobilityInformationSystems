-- Domain users
INSERT INTO users (name, email, gender, status) VALUES ('Goran Skoric', 'Goran@example.com', 'male', 'active');

-- Auth accounts (password: "password")
INSERT INTO accounts (name, email, password)
VALUES ('user', 'user@user.com', '$2a$10$cYUXXNkDYAyxNqvdoXwapelF12LpWQsLRA9Bwy1kg4uQxfwNvFxGG');

INSERT INTO accounts (name, email, password)
VALUES ('admin', 'admin@admin.com', '$2a$10$cYUXXNkDYAyxNqvdoXwapelF12LpWQsLRA9Bwy1kg4uQxfwNvFxGG');

-- Roles
INSERT INTO roles (name) VALUES ('USER');
INSERT INTO roles (name) VALUES ('ADMIN');

-- Account roles
INSERT INTO accounts_roles (account_id, role_id) VALUES (1, 1);
INSERT INTO accounts_roles (account_id, role_id) VALUES (2, 1);
INSERT INTO accounts_roles (account_id, role_id) VALUES (2, 2);
