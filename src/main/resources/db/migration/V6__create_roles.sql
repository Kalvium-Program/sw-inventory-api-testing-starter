CREATE TABLE roles (
  id   BIGSERIAL PRIMARY KEY,
  name VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE user_roles (
  user_id BIGINT NOT NULL REFERENCES users (id),
  role_id BIGINT NOT NULL REFERENCES roles (id),
  UNIQUE (user_id, role_id)
);

INSERT INTO roles (name) VALUES ('ADMIN'), ('MANAGER'), ('STAFF');

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u CROSS JOIN roles r WHERE r.name = 'STAFF';
