# URL Shortener

## Overview

This project is a RESTful URL Shortener service built using Spring Boot. It allows users to shorten long URLs into unique short codes and redirect back to the original URL using the generated short code.

The application stores URL mappings in an H2 in-memory database and exposes REST APIs for URL shortening and redirection.

---

## Tech Stack

- Java 17
- Spring Boot 3.5.3
- Spring Data JPA
- H2 Database
- Maven

---

## Features

- Generate unique short URLs
- Redirect short URLs to the original URL
- Prevent duplicate URL entries by returning the existing short code
- Random 6-character alphanumeric short-code generation
- Input validation
- Exception handling
- H2 in-memory database support

---

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── exception
 └── util
```

---

## API Endpoints

### 1. Shorten URL

**POST**

```
/shorten
```

Request

```json
{
    "url": "https://google.com"
}
```

Response

```json
{
    "shortCode": "qCPQy7"
}
```

---

### 2. Redirect URL

**GET**

```
/{shortCode}
```

Example

```
GET /qCPQy7
```

Redirects to:

```
https://google.com
```

---

## Error Responses

### Invalid URL

```
400 Bad Request
```

Example

```json
{
    "status":400,
    "message":"Invalid URL"
}
```

---

### Short URL Not Found

```
404 Not Found
```

Example

```json
{
    "status":404,
    "message":"Short URL not found"
}
```

---

## Running the Project

Clone the repository

```
git clone <repository-url>
```

Navigate to the project

```
cd url-shortener
```

Run

```
mvn spring-boot:run
```

The application starts on

```
http://localhost:8080
```

---

## Database

H2 Console

```
http://localhost:8080/h2-console
```

JDBC URL

```
jdbc:h2:mem:urlshortenerdb
```

Username

```
sa
```

Password

```
(empty)
```

---

## Future Improvements

- Custom aliases
- URL expiration
- Click analytics
- Redis caching
- Rate limiting
- User authentication

---

## Author

Nishitha R. Lokande