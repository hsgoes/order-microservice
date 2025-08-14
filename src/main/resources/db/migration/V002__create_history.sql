--CREATE TABLE coverages (
--    id UUID PRIMARY KEY,
--    order_id UUID NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
--    type VARCHAR(100),
--    value VARCHAR(50)
--);

CREATE TABLE history (
    order_id UUID NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    status VARCHAR(50) NOT NULL,
    timestamp TIMESTAMP NOT NULL,
    PRIMARY KEY (order_id, timestamp)
);