# Expense Tracker

A personal expense management REST API built using Java 21 and Spring Boot.

Expense Tracker is a backend application designed to help users manage their personal expenses through RESTful APIs. It supports expense management, user authentication, and category management using a MySQL database.

The project follows a layered architecture using Spring Boot, Spring Data JPA, and Spring Security.

## Features

### User Management

- User registration and login.
- Password hashing using BCrypt.
- JWT-based authentication.

### Expense Management

- Create new expenses.
- View all expenses.
- View expense details by ID.
- Update existing expenses.
- Delete expenses.
- Automatically associate expenses with the authenticated user.

### Category Management

- Predefined default categories.
- Create custom categories.
- User-specific custom categories.
- Prevent duplicate category names.

### Security

- Spring Security integration.
- JWT-based authentication for protected endpoints.
- User-specific data access.
- Secure password storage using BCrypt.

## Technology Stack

| Technology      | Purpose                              |
| --------------- | ------------------------------------ |
| Java 21         | Backend programming language         |
| Spring Boot     | Backend application framework        |
| Spring Security | Application security                 |
| Spring Data JPA | Database interaction                 |
| Hibernate       | ORM framework                        |
| MySQL           | Relational database                  |
| JWT             | Token-based authentication           |
| BCrypt          | Password hashing                     |
| Maven           | Dependency management and build tool |
| Git & GitHub    | Version control                      |

## Project Structure

```text
src/main/java/com/vinit/Expense_Tracker/
|
|-- configuration/
|   |-- JwtConfiguration.java
|   |-- PasswordConfiguration.java
|   |-- SecurityConfiguration.java
|
|-- controller/
|   |-- CategoryController.java
|   |-- ExpenseController.java
|   |-- UserController.java
|
|-- dto/
|   |-- CategoryRequest.java
|   |-- CategoryResponse.java
|   |-- ErrorResponse.java
|   |-- ExpensePatchRequest.java
|   |-- ExpenseRequest.java
|   |-- ExpenseResponse.java
|   |-- SignInRequest.java
|   |-- SignInResponse.java
|   |-- SignUpRequest.java
|
|-- exception/
|   |-- CategoryAlreadyExistsException.java
|   |-- ExpenseNotFoundException.java
|   |-- GlobalExceptionHandler.java
|   |-- InvalidCredentialsException.java
|   |-- UserAlreadyExistsException.java
|
|-- model/
|   |-- Category.java
|   |-- CategoryType.java
|   |-- Expense.java
|   |-- User.java
|
|-- repository/
|   |-- CategoryRepo.java
|   |-- ExpenseRepo.java
|   |-- UserRepo.java
|
|-- service/
|   |-- CategoryService.java
|   |-- ExpenseService.java
|   |-- JwtService.java
|   |-- UserService.java
|
|-- ExpenseTrackerApplication.java
```

### Package Responsibilities

- **configuration:** Contains application configuration, JWT and Spring Security setup.
- **controller:** Handles incoming HTTP requests and API responses.
- **dto:** Contains Data Transfer Objects for request and response handling.
- **exception:** Handles application-specific exceptions and global error responses.
- **model:** Contains JPA entities and category types.
- **repository:** Handles database operations using Spring Data JPA.
- **service:** Contains business logic and application operations.

## Database Design

The application uses MySQL as its relational database and Spring Data JPA with Hibernate for database interaction.

### Entities

**1. User**

- Stores registered user information.
- Contains username, email, and hashed password.
- Username and email must be unique.

**2. Expense**

- Stores individual expense records.
- Contains title, amount, date, and description.
- Each expense belongs to a specific user and category.

**3. Category**

- Stores expense categories.
- Supports both default and custom categories.
- Default categories are shared among users.
- Custom categories are associated with their respective owners.

### Entity Relationships

- One User can have multiple Expenses.
- One User can have multiple Custom Categories.
- One Category can be associated with multiple Expenses.
- Each Expense belongs to one User and one Category.

### Foreign Keys

| Table    | Foreign Key | References   |
| -------- | ----------- | ------------ |
| Expense  | user_id     | User(id)     |
| Expense  | category_id | Category(id) |
| Category | user_id     | User(id)     |

### Category Types

Categories are classified using an enum:

- DEFAULT
- CUSTOM

Default categories have no associated user, while custom categories are linked to their owner.

## API Endpoints

The application exposes RESTful endpoints for user authentication, expense management, and category management.

### 1. User Authentication

Base URL: `/users`

| HTTP Method | Endpoint        | Description                                            |
| ----------- | --------------- | ------------------------------------------------------ |
| POST        | `/users/signup` | Register a new user                                    |
| POST        | `/users/signin` | Authenticate a user and obtain a JWT                   |
| GET         | `/users`        | Retrieve all users (subject to security configuration) |

### 2. Expense Management

Base URL: `/expenses`

All expense endpoints require JWT authentication.

| HTTP Method | Endpoint                         | Description                                     |
| ----------- | -------------------------------- | ----------------------------------------------- |
| POST        | `/expenses/add`                  | Create a new expense                            |
| GET         | `/expenses`                      | Retrieve all expenses of the authenticated user |
| GET         | `/expenses/{id}`                 | Retrieve an expense by ID                       |
| PUT         | `/expenses/update/{id}`          | Update an existing expense                      |
| PATCH       | `/expenses/specific_update/{id}` | Partially update an expense                     |
| DELETE      | `/expenses/delete/{id}`          | Delete an expense                               |

### 3. Category Management

Base URL: `/categories`

All category endpoints require JWT authentication.

| HTTP Method | Endpoint                  | Description                                   |
| ----------- | ------------------------- | --------------------------------------------- |
| GET         | `/categories`             | Retrieve default and user-specific categories |
| POST        | `/categories/newCategory` | Create a custom category                      |

### Authentication

Protected endpoints use JWT-based authentication.

Include the access token in the HTTP Authorization header:

```http
Authorization: Bearer <your-jwt-token>
```

## Setup and Installation

Follow these steps to run the project locally.

### Prerequisites

Make sure you have the following installed:

- Java 21 or later
- Maven
- MySQL Server
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/Vinit2115/Expense-Tracker.git
cd Expense-Tracker
```

### 2. Create the MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE expense_tracker;
```

### 3. Configure Environment Variables

The application uses environment variables to manage sensitive configuration values.

Configure the following variables in your system:

| Variable    | Description                     |
| ----------- | ------------------------------- |
| DB_USERNAME | MySQL username                  |
| DB_PASSWORD | MySQL password                  |
| JWT_SECRET  | Secret key used for JWT signing |

Make sure to provide a sufficiently strong JWT secret compatible with your application's signing algorithm.

Never commit your actual database credentials or JWT secret to GitHub.

### 4. Run the Application

Using Maven Wrapper:

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

Alternatively, you can run the application from IntelliJ IDEA by executing `ExpenseTrackerApplication.java`.

### 5. Access the Application

Once the application starts successfully, the REST API will be available at:

```text
http://localhost:8080
```

## Exception Handling

The application uses Spring Boot's `@RestControllerAdvice` to handle application-specific exceptions centrally.

A consistent error response is returned when an exception occurs.

### Supported Exceptions

| Exception                      | HTTP Status      | Description                                            |
| ------------------------------ | ---------------- | ------------------------------------------------------ |
| UserAlreadyExistsException     | 409 Conflict     | User already exists                                    |
| InvalidCredentialsException    | 401 Unauthorized | Invalid login credentials                              |
| ExpenseNotFoundException       | 404 Not Found    | Requested expense does not exist or cannot be accessed |
| CategoryAlreadyExistsException | 409 Conflict     | Category already exists                                |

### Error Response Format

Error responses follow a consistent JSON structure:

```json
{
  "timestamp": "2026-12-17T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Expense not found"
}
```

The error response contains:

- `timestamp`: Date and time when the error occurred.
- `status`: HTTP status code.
- `error`: HTTP status description.
- `message`: Detailed error message.

## Future Improvements

- [ ] Implement pagination and sorting for expenses.
- [ ] Add expense filtering by category and date range.
- [ ] Introduce monthly expense summaries.
- [ ] Add category-wise expense reports.
- [ ] Implement automated unit and integration tests.
- [ ] Integrate Swagger/OpenAPI documentation.
- [ ] Deploy the application to a cloud platform.
