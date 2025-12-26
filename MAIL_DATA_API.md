# Mail Data API Documentation
## Overview
This API provides endpoints to retrieve and search mail data with pagination support.
## Endpoints
### 1. Get All Mails (Paginated)
**Endpoint:** `GET /api/mail-data`
**Query Parameters:**
- `page` (optional, default: 0) - Page number
- `size` (optional, default: 10) - Number of items per page
- `sortBy` (optional, default: id) - Field to sort by
- `sortDirection` (optional, default: desc) - Sort direction (asc or desc)
**Example Request:**
```
GET /api/mail-data?page=0&size=10&sortBy=recipient&sortDirection=asc
```
**Example Response:**
```json
{
  "content": [
    {
      "id": "123e4567-e89b-12d3-a456-426614174000",
      "userId": "789e4567-e89b-12d3-a456-426614174000",
      "recipient": "user@example.com",
      "subjectTitle": "Welcome Email",
      "body": "Welcome to our service..."
    }
  ],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 100,
  "totalPages": 10,
  "first": true,
  "last": false
}
```
### 2. Search Mails by Email (Paginated)
**Endpoint:** `GET /api/mail-data/search`
**Query Parameters:**
- `email` (required) - Email address to search for (case-insensitive, partial match)
- `page` (optional, default: 0) - Page number
- `size` (optional, default: 10) - Number of items per page
- `sortBy` (optional, default: id) - Field to sort by
- `sortDirection` (optional, default: desc) - Sort direction (asc or desc)
**Example Request:**
```
GET /api/mail-data/search?email=john&page=0&size=10
```
**Example Response:**
```json
{
  "content": [
    {
      "id": "123e4567-e89b-12d3-a456-426614174000",
      "userId": "789e4567-e89b-12d3-a456-426614174000",
      "recipient": "john@example.com",
      "subjectTitle": "Account Verification",
      "body": "Please verify your account..."
    }
  ],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 5,
  "totalPages": 1,
  "first": true,
  "last": true
}
```
### 3. Get Mails by User Email (Exact Match)
**Endpoint:** `GET /api/mail-data/user/email/{email}`
**Path Parameters:**
- `email` (required) - User email address (exact match)
**Query Parameters:**
- `page` (optional, default: 0) - Page number
- `size` (optional, default: 10) - Number of items per page
- `sortBy` (optional, default: id) - Field to sort by
- `sortDirection` (optional, default: desc) - Sort direction (asc or desc)
**Example Request:**
```
GET /api/mail-data/user/email/john@example.com?page=0&size=10
```
**Example Response:**
```json
{
  "content": [
    {
      "id": "123e4567-e89b-12d3-a456-426614174000",
      "userId": "789e4567-e89b-12d3-a456-426614174000",
      "recipient": "john@example.com",
      "subjectTitle": "Welcome Email",
      "body": "Welcome to our service..."
    },
    {
      "id": "223e4567-e89b-12d3-a456-426614174001",
      "userId": "789e4567-e89b-12d3-a456-426614174000",
      "recipient": "john@example.com",
      "subjectTitle": "Password Reset",
      "body": "Reset your password..."
    }
  ],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 2,
  "totalPages": 1,
  "first": true,
  "last": true
}
```
### 4. Get Mails by User ID
**Endpoint:** `GET /api/mail-data/user/id/{userId}`
**Path Parameters:**
- `userId` (required) - User UUID
**Query Parameters:**
- `page` (optional, default: 0) - Page number
- `size` (optional, default: 10) - Number of items per page
- `sortBy` (optional, default: id) - Field to sort by
- `sortDirection` (optional, default: desc) - Sort direction (asc or desc)
**Example Request:**
```
GET /api/mail-data/user/id/789e4567-e89b-12d3-a456-426614174000?page=0&size=10
```
**Example Response:**
```json
{
  "content": [
    {
      "id": "123e4567-e89b-12d3-a456-426614174000",
      "userId": "789e4567-e89b-12d3-a456-426614174000",
      "recipient": "john@example.com",
      "subjectTitle": "Welcome Email",
      "body": "Welcome to our service..."
    },
    {
      "id": "223e4567-e89b-12d3-a456-426614174001",
      "userId": "789e4567-e89b-12d3-a456-426614174000",
      "recipient": "john@example.com",
      "subjectTitle": "Password Reset",
      "body": "Reset your password..."
    }
  ],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 2,
  "totalPages": 1,
  "first": true,
  "last": true
}
```
### 5. Get Mails by Subject
**Endpoint:** `GET /api/mail-data/subject/{subject}`

**Path Parameters:**
- `subject` (required) - Mail subject (e.g., "booking-confirmation", "welcome-mail")

**Query Parameters:**
- `page` (optional, default: 0) - Page number
- `size` (optional, default: 10) - Number of items per page
- `sortBy` (optional, default: id) - Field to sort by
- `sortDirection` (optional, default: desc) - Sort direction (asc or desc)

**Example Request:**
```
GET /api/mail-data/subject/booking-confirmation?page=0&size=10
```

**Example Response:**
```json
{
  "content": [
    {
      "id": "123e4567-e89b-12d3-a456-426614174000",
      "userId": "789e4567-e89b-12d3-a456-426614174000",
      "recipient": "john@example.com",
      "subjectTitle": "booking-confirmation",
      "body": "Your booking has been confirmed..."
    },
    {
      "id": "323e4567-e89b-12d3-a456-426614174002",
      "userId": "889e4567-e89b-12d3-a456-426614174001",
      "recipient": "jane@example.com",
      "subjectTitle": "booking-confirmation",
      "body": "Your booking has been confirmed..."
    }
  ],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 2,
  "totalPages": 1,
  "first": true,
  "last": true
}
```

### 6. Get Mail by ID
**Endpoint:** `GET /api/mail-data/{id}`
**Path Parameters:**
- `id` (required) - UUID of the mail
**Example Request:**
```
GET /api/mail-data/123e4567-e89b-12d3-a456-426614174000
```
**Example Response:**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "userId": "789e4567-e89b-12d3-a456-426614174000",
  "recipient": "user@example.com",
  "subjectTitle": "Welcome Email",
  "body": "Welcome to our service..."
}
```
## Data Models
### MailDataResponse
- `id` (UUID) - Unique identifier of the mail
- `userId` (UUID) - User ID who sent/received the mail
- `recipient` (String) - Email address of the recipient
- `subjectTitle` (String) - Subject of the email
- `body` (String) - Body content of the email
### PageResponse<T>
- `content` (List<T>) - List of items in the current page
- `pageNumber` (int) - Current page number (0-based)
- `pageSize` (int) - Number of items per page
- `totalElements` (long) - Total number of items across all pages
- `totalPages` (int) - Total number of pages
- `first` (boolean) - Whether this is the first page
- `last` (boolean) - Whether this is the last page
## Implementation Details
### Components Created:
1. **MailRepository** - JPA repository for Mail entity with custom search methods
2. **MailDataService** - Service interface defining mail data operations
3. **MailDataServiceImpl** - Service implementation with pagination logic
4. **MailDataController** - REST controller exposing mail data endpoints
5. **MailDataResponse** - DTO for mail data responses
6. **PageResponse** - Generic DTO for paginated responses
### Features:
- Full pagination support with customizable page size and sorting
- Case-insensitive email search with partial matching
- Exact email match search for specific user emails
- User ID based search for retrieving all mails for a specific user
- Subject-based search for retrieving all mails with a specific subject
- RESTful API design following Spring best practices
- Transaction management with read-only optimization
- Proper error handling for non-existent mail IDs
## Endpoint Summary
| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/mail-data` | GET | Get all mails with pagination |
| `/api/mail-data/search?email={email}` | GET | Search mails by email (partial match) |
| `/api/mail-data/user/email/{email}` | GET | Get mails by user email (exact match) |
| `/api/mail-data/user/id/{userId}` | GET | Get mails by user ID |
| `/api/mail-data/subject/{subject}` | GET | Get mails by subject |
| `/api/mail-data/{id}` | GET | Get a specific mail by ID |
