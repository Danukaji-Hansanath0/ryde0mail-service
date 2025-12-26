# Mail Service Database Schema Fix

## Problem
The `body` column in the `mails` table was defined as `VARCHAR(255)`, which is too short for email content, especially HTML emails. This caused the error:
```
ERROR: value too long for type character varying(255)
```

## Solution Applied

### 1. Updated the Mail Entity
Modified `/mnt/projects/Ride/mail-service/src/main/java/com/ride/mailservice/model/Mail.java`:
- Changed `body` field from `private String body;` to include column definition:
  ```java
  @Column(columnDefinition = "TEXT")
  private String body;
  ```

### 2. Database Migration Required
Since the database already exists, you need to manually alter the table:

```sql
ALTER TABLE mails ALTER COLUMN body TYPE TEXT;
```

### How to Apply the Fix

#### Option 1: Use the provided SQL script
```bash
cd /mnt/projects/Ride/mail-service
PGPASSWORD=mailervice123 psql -h localhost -p 5434 -U mailservice -d maildb -f ALTER_MAILS_TABLE.sql
```

#### Option 2: Run the SQL command directly
```bash
PGPASSWORD=mailervice123 psql -h localhost -p 5434 -U mailservice -d maildb -c "ALTER TABLE mails ALTER COLUMN body TYPE TEXT;"
```

#### Option 3: Use any PostgreSQL client
Connect to the database and run:
```sql
ALTER TABLE mails ALTER COLUMN body TYPE TEXT;
```

### 3. Rebuild and Restart
After applying the database change:
```bash
cd /mnt/projects/Ride/mail-service
mvn clean compile
mvn spring-boot:run
```

## Additional Notes
- The `ddl-auto: update` setting in `application.yml` will handle this automatically for new databases
- For existing databases, manual migration is required
- The TEXT type supports up to 1GB of text data, which is more than sufficient for email bodies

## Related Fixes Already Applied
1. Fixed `MailboxMessageRepository` - removed invalid `update()` method
2. Fixed `MailboxMessageRepository` - removed invalid `countByMailbox_IdAndReadFalse()` method
3. Fixed `Message` entity - added proper JSONB type handling for `headers` column using `@JdbcTypeCode`

