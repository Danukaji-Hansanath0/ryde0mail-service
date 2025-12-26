-- Fix the body column in mails table to support longer email content
-- Run this script manually on your database before restarting the application

ALTER TABLE mails
ALTER COLUMN body TYPE TEXT;

-- Also fix the recipient column if it needs to be longer
-- ALTER TABLE mails
-- ALTER COLUMN recipient TYPE TEXT;

