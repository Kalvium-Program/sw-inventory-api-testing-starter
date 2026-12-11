CREATE TABLE stock_movements (
  id         BIGSERIAL PRIMARY KEY,
  product_id BIGINT      NOT NULL REFERENCES products (id),
  quantity   INTEGER     NOT NULL CHECK (quantity > 0),
  reason     VARCHAR(20) NOT NULL,
  moved_at   TIMESTAMP   NOT NULL DEFAULT now()
);
