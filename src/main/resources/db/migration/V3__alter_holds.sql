-- V3__alter_holds.sql
-- Safely alter holds.hold_id from VARCHAR(40) to VARCHAR(50)

-- Step 1: Drop the unique index (safe - we know the name)
IF EXISTS (SELECT * FROM sys.indexes WHERE name = 'ux_holds_session_offer_active' AND object_id = OBJECT_ID('holds'))
BEGIN
    DROP INDEX ux_holds_session_offer_active ON holds;
END
GO

-- Step 2: Drop foreign key constraint from orders table
DECLARE @fk_name NVARCHAR(200);
SELECT @fk_name = name 
FROM sys.foreign_keys 
WHERE parent_object_id = OBJECT_ID('orders') 
  AND referenced_object_id = OBJECT_ID('holds')
  AND name LIKE '%fk_orders_holds%';

IF @fk_name IS NOT NULL
BEGIN
    EXEC('ALTER TABLE orders DROP CONSTRAINT ' + @fk_name);
END
GO

-- Step 3: Drop primary key constraint from holds (dynamically find the name)
DECLARE @pk_name NVARCHAR(200);
SELECT @pk_name = name 
FROM sys.key_constraints 
WHERE type = 'PK' 
  AND parent_object_id = OBJECT_ID('holds');

IF @pk_name IS NOT NULL
BEGIN
    EXEC('ALTER TABLE holds DROP CONSTRAINT ' + @pk_name);
END
GO

-- Step 4: Alter the column lengths
ALTER TABLE holds ALTER COLUMN hold_id VARCHAR(50) NOT NULL;
GO

ALTER TABLE orders ALTER COLUMN hold_id VARCHAR(50) NOT NULL;
GO

-- Step 5: Recreate primary key
ALTER TABLE holds ADD CONSTRAINT PK_holds PRIMARY KEY (hold_id);
GO

-- Step 6: Recreate foreign key
ALTER TABLE orders ADD CONSTRAINT fk_orders_holds 
    FOREIGN KEY (hold_id) REFERENCES holds(hold_id);
GO

-- Step 7: Recreate unique index
CREATE UNIQUE INDEX ux_holds_session_offer_active 
    ON holds(session_id, offer_id) 
    WHERE status = 'ACTIVE';
GO