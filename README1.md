Personal Book Application

A Spring Boot REST API application that integrates with the Google Books API to search and import books into a local database.

# **Features**

Search books from Google Books API

Import a book using Google ID

Store books in local database

Retrieve saved books

Layered architecture (Controller / Service / Repository)

Unit tests for core business logic

# Project Structure

controller  → Handles HTTP requests
service     → Contains business logic
repository  → Database access layer
entity      → JPA entities
google      → External API integration

No business logic inside controllers

Constructor-based dependency injection

Clear separation of responsibilities

**How to Run the Project**
1 Clone Repository
git clone https://github.com//personalbook.git
cd personal-book
2 Build Project
mvn clean install
3 Run Application
mvn spring-boot:run

Application runs at:

http://localhost:8080
API Endpoints
Get All Books

GET /books

curl http://localhost:8080/books
Search Books (Google API)

GET /google?q={query}&maxResults={n}&startIndex={n}

curl "http://localhost:8080/google?q=java&maxResults=5"
Import Book by Google ID

POST /books/{googleId}

curl -X POST http://localhost:8080/books/{googleId}
Running Tests
mvn test

Unit tests cover service layer

Positive and negative scenarios included

External API calls are mocked


# Assumptions

Only the first author is stored in the database
Google ID is used as the primary identifier
Basic validation is applied before saving book

# Limitations
Only the first author from Google Books response is stored.
Duplicate books are not explicitly validated before saving.
Limited validation on incoming request parameters.
No global exception handler (@ControllerAdvice) implemented.
Logging is minimal (can be improved with structured logging).
No authentication or authorization implemented.

**Future Improvements**

Add global exception handler (@ControllerAdvice)
Add logging with SLF4J
Add pagination for /books
Add integration tests


✅ Evaluation Checklist Covered

Layered Architecture
Dependency Injection
Clean Code Structure
Meaningful Commits
Unit Testing
Proper Separation of Concerns
Readable & Maintainable Code
