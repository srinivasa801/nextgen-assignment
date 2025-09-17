String Transformation API
Overview

This Spring Boot application provides REST APIs to manipulate strings and store transformation history.

Features:
Remove the first and last character of a string
Replace all special characters with underscores (_)
Return a 400 Bad Request for strings shorter than 2 characters
Store transformation history in an H2 in-memory database
Fetch all past transformations via a /history endpoint

Technologies Used
Java 17
Spring Boot
Spring Web
Spring Data JPA
H2 Database
Apache Commons Lang3
Swagger (OpenAPI) for API documentation

Getting Started
Prerequisites
Java 17 or higher
Maven 3.8+



The application will start on http://localhost:2025.

API Endpoints
1. Remove First and Last Character

Endpoint:
GET /remove?original=<input_string>

Description:
Transforms the input string by replacing special characters with underscores and removing the first and last characters. Returns 400 if the input length is less than 2.

Examples:
Input	Output
eloquent	loquen
ab	`` (empty)
123%qwerty+	23___qwerty
a	400 Bad Request
2. Fetch Transformation History

Endpoint:
GET /history

Description:
Returns all stored string transformations including original string, transformed result, and timestamp.

Testing the API
You can test the endpoints using:

Swagger UI:
http://localhost:2025/swagger-ui/index.html

Postman:
Send a GET request to /remove?original=<your_string>
Send a GET request to /history to see all past transformations

Logging
INFO logs indicate incoming requests and successful transformations
WARN logs indicate invalid input

Notes
H2 database is in-memory; all history is lost on application restart
Special characters are replaced with _ before removing first and last characters
