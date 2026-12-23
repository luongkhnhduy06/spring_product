-- Change warehouse ID from INTEGER to BIGINT

ALTER TABLE warehouses
ALTER COLUMN id TYPE BIGINT;