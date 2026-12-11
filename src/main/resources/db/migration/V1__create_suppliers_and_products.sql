CREATE TABLE suppliers (
  id    BIGSERIAL PRIMARY KEY,
  name  VARCHAR(100) NOT NULL UNIQUE,
  email VARCHAR(120)
);
INSERT INTO suppliers (name, email) VALUES
 ('Sharma Stationers',  'orders@sharmastationers.example'),
 ('Bright Electronics', 'sales@brightelectronics.example'),
 ('CleanPro Supplies',  'hello@cleanpro.example');
CREATE TABLE products (
  id          BIGSERIAL PRIMARY KEY,
  sku         VARCHAR(30)    NOT NULL UNIQUE,
  name        VARCHAR(120)   NOT NULL,
  category    VARCHAR(40)    NOT NULL,
  price       NUMERIC(10, 2) NOT NULL CHECK (price > 0),
  stock       INTEGER        NOT NULL DEFAULT 0 CHECK (stock >= 0),
  supplier_id BIGINT         NOT NULL REFERENCES suppliers (id)
);
INSERT INTO products (sku, name, category, price, stock, supplier_id) VALUES
 ('STN-001', 'A4 Copier Paper (500 sheets)', 'STATIONERY',  289.00, 120, 1),
 ('STN-002', 'Blue Ball Pen (box of 50)',    'STATIONERY',  250.00,  18, 1),
 ('ELC-001', 'Wireless Mouse',               'ELECTRONICS', 599.00,  32, 2),
 ('ELC-002', 'USB-C Charging Cable 1m',      'ELECTRONICS', 249.00,   6, 2),
 ('CLN-001', 'Floor Cleaner 5L',             'CLEANING',    420.00,  26, 3),
 ('CLN-002', 'Hand Wash Refill 1L',          'CLEANING',    150.00,  40, 3);
