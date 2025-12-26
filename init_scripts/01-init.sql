-- User Service Database Initialization Script
-- This script will be executed automatically when the PostgreSQL container starts

-- Create extensions if needed
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Grant necessary permissions
GRANT ALL PRIVILEGES ON DATABASE userdb TO mailservice;

-- Create schema if needed
CREATE SCHEMA IF NOT EXISTS public;

-- The tables will be created by Hibernate based on the JPA entities
-- This script is for any additional setup needed

-- You can add custom functions, indexes, or initial data here
COMMENT ON DATABASE userdb IS 'Mail Service Database for Ride Application';

