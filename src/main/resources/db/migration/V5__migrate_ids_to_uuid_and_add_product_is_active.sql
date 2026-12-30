-- Migrate products.id and warehouses.id from BIGINT to UUID (PostgreSQL 17 built-in gen_random_uuid())
-- and add products.is_active to match BaseEntity.

-- 1. Products: migrate id to UUID
ALTER TABLE products
    ADD COLUMN id_new UUID NOT NULL DEFAULT gen_random_uuid();

DO $$
DECLARE
    pk_name TEXT;
BEGIN
    SELECT constraint_name INTO pk_name
    FROM information_schema.table_constraints
    WHERE table_schema = current_schema()
      AND table_name = 'products'
      AND constraint_type = 'PRIMARY KEY';

    IF pk_name IS NOT NULL THEN
        EXECUTE format('ALTER TABLE products DROP CONSTRAINT %I', pk_name);
    END IF;
END $$;

ALTER TABLE products DROP COLUMN id;
ALTER TABLE products RENAME COLUMN id_new TO id;
ALTER TABLE products ADD CONSTRAINT products_pkey PRIMARY KEY (id);

-- Add is_active column to match BaseEntity
ALTER TABLE products
    ADD COLUMN IF NOT EXISTS is_active BOOLEAN NOT NULL DEFAULT TRUE;

-- 2. Warehouses: migrate id to UUID
ALTER TABLE warehouses
    ADD COLUMN id_new UUID NOT NULL DEFAULT gen_random_uuid();

DO $$
DECLARE
    pk_name TEXT;
BEGIN
    SELECT constraint_name INTO pk_name
    FROM information_schema.table_constraints
    WHERE table_schema = current_schema()
      AND table_name = 'warehouses'
      AND constraint_type = 'PRIMARY KEY';

    IF pk_name IS NOT NULL THEN
        EXECUTE format('ALTER TABLE warehouses DROP CONSTRAINT %I', pk_name);
    END IF;
END $$;

ALTER TABLE warehouses DROP COLUMN id;
ALTER TABLE warehouses RENAME COLUMN id_new TO id;
ALTER TABLE warehouses ADD CONSTRAINT warehouses_pkey PRIMARY KEY (id);
