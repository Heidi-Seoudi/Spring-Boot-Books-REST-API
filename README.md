# 📚 Spring Boot Books REST API

A RESTful API built with **Spring Boot** that allows users to manage a
collection of books.\
The application supports full CRUD operations, validation, exception
handling, Swagger documentation, and Spring Security configuration.

------------------------------------------------------------------------

## 🚀 Features

-   ✅ Get all books\
-   ✅ Filter books by category\
-   ✅ Get book by ID\
-   ✅ Create a new book\
-   ✅ Update an existing book\
-   ✅ Delete a book\
-   ✅ Request validation using Jakarta Validation\
-   ✅ Global exception handling\
-   ✅ Swagger / OpenAPI documentation\
-   ✅ Spring Security configuration (extendable)

------------------------------------------------------------------------

## 🛠️ Tech Stack

-   Java 17+
-   Spring Boot
-   Spring Web
-   Spring Validation (Jakarta)
-   Spring Security
-   OpenAPI / Swagger
-   Maven

------------------------------------------------------------------------

## 📂 Project Structure

    com.luv2code.Books
    │
    ├── controller
    │   └── BookController
    │
    ├── entity
    │   ├── Book
    │   └── BookRequest
    │
    ├── exception
    │   ├── BookErrorResponse
    │   ├── BookNotFoundException
    │   └── BookRestExceptionHandler
    │
    └── security (configuration)

------------------------------------------------------------------------

## 📌 API Endpoints

### 🔹 Base URL

    /api/books

### 📖 Get All Books

    GET /api/books

Optional filter:

    GET /api/books?category=Math

### 📖 Get Book By ID

    GET /api/books/{id}

Example:

    GET /api/books/1

### ➕ Create Book

    POST /api/books

Request Body:

``` json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Programming",
  "rating": 5
}
```

Validation Rules:

-   Title: 1--30 characters
-   Author: 1--40 characters
-   Category: 1--30 characters
-   Rating: 1--5

### ✏️ Update Book

    PUT /api/books/{id}

### ❌ Delete Book

    DELETE /api/books/{id}

------------------------------------------------------------------------

## ⚠️ Error Handling

Example error response:

``` json
{
  "message": "Book with id: 10 was not found",
  "status": 404,
  "timeStamp": 1700000000000
}
```

------------------------------------------------------------------------

## 📄 Swagger API Documentation

After running:

    http://localhost:8080/swagger-ui/index.html

------------------------------------------------------------------------

## 🔐 Security

Spring Security configuration is included and can be extended to
support:

-   JWT authentication
-   Role-based access control
-   Database integration

------------------------------------------------------------------------

## ▶️ Running the Application

Clone the repository:

    git clone https://github.com/your-username/spring-boot-books-api.git

Navigate to project:

    cd spring-boot-books-api

Run:

    mvn spring-boot:run

------------------------------------------------------------------------

## 📌 Future Improvements

-   Connect to a database
-   Add JPA / Hibernate
-   Implement JWT authentication
-   Add pagination & sorting
-   Add unit & integration tests
-   Dockerize the application

