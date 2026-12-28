CREATE TABLE IF NOT EXISTS invoices (
    id UUID PRIMARY KEY,
    customer_name VARCHAR(50) NOT NULL,
    quantity INTEGER NOT NULL,
    total_amount NUMERIC(12, 2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'UNPAID',
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);