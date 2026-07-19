# URL Shortener - Design Document

## Overview

The application is designed as a RESTful URL Shortener using Spring Boot.

It follows a layered architecture to separate responsibilities and improve maintainability.

---

# Architecture

The project consists of the following layers:

## Controller

Responsible for exposing REST APIs.

- POST /shorten
- GET /{shortCode}

The controller accepts requests, invokes the service layer, and returns the appropriate HTTP response.

---

## Service

Contains the business logic.

Responsibilities include:

- Validate incoming URLs
- Check whether the URL already exists
- Generate unique short codes
- Store URL mappings
- Retrieve original URLs
- Throw exceptions when a short code does not exist

---

## Repository

Uses Spring Data JPA to communicate with the H2 database.

Provides methods for:

- Finding URLs by original URL
- Finding URLs by short code
- Saving URL mappings

---

## Entity

Represents the URL mapping table.

Each record contains:

- ID
- Original URL
- Short Code
- Created Timestamp

---

## Utility

A utility class is used for generating random 6-character alphanumeric short codes.

Collision handling ensures uniqueness before storing the generated code.

---

# Database

The application uses an H2 in-memory database.

Reasons:

- Lightweight
- No external installation required
- Suitable for development and assignment purposes
- Easy integration with Spring Boot

---

# Design Decisions

### Duplicate URLs

If a URL has already been shortened, the existing short code is returned instead of creating another database entry.

This avoids unnecessary duplication.

---

### Short Code Generation

Random 6-character alphanumeric strings are generated.

Before saving, the application checks whether the generated code already exists.

If it exists, another code is generated.

---

### Validation

The application validates:

- Empty URLs
- Invalid URL formats

Invalid input returns HTTP 400.

---

### Exception Handling

Custom exception handling has been implemented.

- Invalid URL → HTTP 400
- Short URL not found → HTTP 404

This provides meaningful responses instead of generic server errors.

---

# Future Enhancements

The following improvements can be added in a production-ready system:

- URL expiration
- Custom aliases
- Click analytics
- Redis caching
- Rate limiting
- User authentication
- Distributed short-code generation
- Monitoring and logging

---

# Assumptions

- Short codes are 6 characters long.
- Duplicate URLs reuse the existing short code.
- H2 database is sufficient for assignment purposes.
- Random short-code generation is acceptable for this implementation.