# Email Templates

This directory contains Thymeleaf email templates for the Ride mail service.

## Location
```
mail-service/src/main/resources/templates/
```

## Available Templates

### 1. welcome.html
**Purpose:** Welcome new users and account activation

**Required Variables:**
- `userName` - User's display name
- `activationLink` - Account activation URL

**Optional Variables:**
- `expiryDate` - Link expiration date

**Example Usage:**
```json
{
  "template": "welcome",
  "model": {
    "userName": "John Doe",
    "activationLink": "https://ride.com/activate/abc123",
    "expiryDate": "2025-12-31"
  }
}
```

---

### 2. password-reset.html
**Purpose:** Password reset requests

**Required Variables:**
- `userName` - User's display name
- `resetLink` - Password reset URL
- `expirationTime` - Link validity duration
- `ipAddress` - Request origin IP

**Example Usage:**
```json
{
  "template": "password-reset",
  "model": {
    "userName": "Jane Smith",
    "resetLink": "https://ride.com/reset/xyz789",
    "expirationTime": "30 minutes",
    "ipAddress": "192.168.1.1"
  }
}
```

---

### 3. booking-confirmation.html
**Purpose:** Ride booking confirmations

**Required Variables:**
- `bookingId` - Unique booking identifier
- `customerName` - Customer name
- `pickupLocation` - Pickup address
- `dropoffLocation` - Destination address
- `pickupTime` - Scheduled pickup time
- `vehicleType` - Type of vehicle booked
- `estimatedFare` - Estimated cost

**Optional Variables:**
- `driverName` - Assigned driver name

**Example Usage:**
```json
{
  "template": "booking-confirmation",
  "model": {
    "bookingId": "BK-2025-001",
    "customerName": "Michael Johnson",
    "pickupLocation": "123 Main St",
    "dropoffLocation": "456 Oak Ave",
    "pickupTime": "2025-12-26T15:30:00",
    "vehicleType": "Sedan",
    "estimatedFare": "$25.50",
    "driverName": "Robert Williams"
  }
}
```

---

### 4. test-template.html
**Purpose:** Testing mail service functionality

**Required Variables:**
- `message` - Test message content

**Example Usage:**
```json
{
  "template": "test-template",
  "model": {
    "message": "This is a test email"
  }
}
```

---

## Creating New Templates

1. Create a new `.html` file in this directory
2. Use Thymeleaf syntax for dynamic content:
   ```html
   <span th:text="${variableName}">Default Value</span>
   ```
3. Add conditional rendering:
   ```html
   <p th:if="${condition}">Conditional content</p>
   ```
4. Loop through collections:
   ```html
   <li th:each="item : ${items}" th:text="${item}">Item</li>
   ```

## Thymeleaf Syntax Reference

- **Text replacement:** `th:text="${variable}"`
- **Link URLs:** `th:href="${link}"`
- **Conditional:** `th:if="${condition}"`
- **Loops:** `th:each="item : ${collection}"`
- **Inline text:** `[[${variable}]]`

## Testing Templates

Use the test endpoint with curl:
```bash
curl -X POST http://localhost:8084/api/mail/send-mail \
  -H "Content-Type: application/json" \
  -d '{
    "from": "test@ride.com",
    "to": ["recipient@example.com"],
    "subject": "Test Subject",
    "template": "test-template",
    "model": {
      "message": "Hello World"
    },
    "html": true
  }'
```

## Notes

- Templates use UTF-8 encoding
- HTML emails should include inline CSS for better compatibility
- Always provide default values for variables in templates
- Test templates with various email clients for compatibility

