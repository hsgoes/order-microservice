CREATE TABLE orders (
    id UUID PRIMARY KEY,
    customer_id UUID NOT NULL,
    product_id UUID NOT NULL,
    category VARCHAR(100),
    state VARCHAR(50),
    sales_channel VARCHAR(100),
    payment_method VARCHAR(50),
    total_monthly_premium_amount NUMERIC(15,2),
    insured_amount NUMERIC(15,2),
    subscription_accepted BOOLEAN NOT NULL DEFAULT FALSE,
    payment_accepted BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    finished_at TIMESTAMP,
    assistances TEXT[] -- lista de assistências como array de texto
);

--CREATE TABLE coverages (
--    id UUID PRIMARY KEY,
--    order_id UUID NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
--    type VARCHAR(100),
--    value VARCHAR(50)
--);