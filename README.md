# Book Library API

A RESTful backend for an online bookstore built with Java and Spring Boot. The application provides book and category management, user authentication, shopping cart functionality, and order processing.

The project demonstrates backend development practices including layered architecture, REST API design, JWT-based authentication, role-based authorization, database migrations, containerization, and integration testing.

## Features

- **Authentication and Authorization**
   - User registration and login.
   - JWT-based authentication.
   - Role-based access control with `USER` and `ADMIN` roles.
   - Password encryption using BCrypt.

- **Book Management**
   - Retrieve all books with pagination and sorting.
   - Retrieve a book by ID.
   - Create, update, and delete books.
   - Soft deletion to preserve database records.

- **Category Management**
   - Retrieve all categories and individual categories.
   - Create, update, and delete categories.
   - Retrieve books belonging to a category.

- **Shopping Cart**
   - Retrieve the current user's shopping cart.
   - Add books to the cart.
   - Update cart item quantities.
   - Remove items from the cart.

- **Order Management**
   - Place orders.
   - Retrieve the current user's orders.
   - Retrieve order items.
   - Retrieve a specific order item.
   - Update order status (admin only).

## Technologies

| Technology | Purpose |
|---|---|
| Java 17 | Main programming language |
| Spring Boot 4 | Application framework |
| Spring Web | REST API development |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database access |
| Hibernate | ORM |
| MySQL 8 | Relational database |
| Liquibase | Database migrations |
| JWT (JJWT) | Token-based authentication |
| MapStruct | DTO mapping |
| Lombok | Boilerplate code reduction |
| Springdoc OpenAPI | API documentation |
| Maven | Dependency and build management |
| Docker & Docker Compose | Containerization |
| JUnit 5, MockMvc | Testing |
| Testcontainers | Database integration testing |
| JaCoCo | Test coverage reports |
| Checkstyle | Code style validation |

## Architecture

The application follows a layered architecture:

```mermaid
flowchart TD
    A[Client] --> B[Spring Security / JWT Filter]
    B --> C[REST Controllers]
    C --> D[Service Layer]
    D --> E[Repository Layer]
    E --> F[(MySQL Database)]
```

- **Controllers** handle HTTP requests and responses.
- **Services** contain business logic.
- **Repositories** provide database operations.
- **Entities** represent database tables.
- **DTOs** define API request and response structures.
- **Mappers** convert between entities and DTOs.

## API Endpoints

All endpoints use the `/api` context path.

### Authentication

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/auth/registration` | Register a new user | Public |
| POST | `/api/auth/login` | Authenticate and receive a JWT | Public |

### Books

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/books` | Retrieve books (pagination and sorting) | USER |
| GET | `/api/books/{id}` | Retrieve a book by ID | USER |
| POST | `/api/books` | Create a book | ADMIN |
| PUT | `/api/books/{id}` | Update a book | ADMIN |
| DELETE | `/api/books/{id}` | Soft-delete a book | ADMIN |

### Categories

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/categories` | Retrieve all categories | USER |
| GET | `/api/categories/{id}` | Retrieve a category by ID | USER |
| GET | `/api/categories/{id}/books` | Retrieve books in a category | USER |
| POST | `/api/categories` | Create a category | ADMIN |
| PUT | `/api/categories/{id}` | Update a category | ADMIN |
| DELETE | `/api/categories/{id}` | Soft-delete a category | ADMIN |

### Shopping Cart

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/cart` | Retrieve the current user's cart | Authenticated |
| POST | `/api/cart` | Add a book to the cart | Authenticated |
| PUT | `/api/cart/items/{cartItemId}` | Update cart item quantity | Authenticated |
| DELETE | `/api/cart/items/{cartItemId}` | Remove an item from the cart | Authenticated |

### Orders

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/orders` | Create an order | USER |
| GET | `/api/orders` | Retrieve the current user's orders | USER |
| GET | `/api/orders/{orderId}/items` | Retrieve items in an order | USER |
| GET | `/api/orders/{orderId}/items/{itemId}` | Retrieve a specific order item | USER |
| PATCH | `/api/orders/{id}` | Update order status | ADMIN |

## Database

The application uses MySQL as its relational database.

Liquibase manages database schema changes through versioned changelog files. Hibernate uses schema validation to ensure that the entity mappings match the database structure.

The domain model includes users, roles, books, categories, shopping carts, cart items, orders, and order items.

Many-to-many relationships are used between books and categories. Shopping carts and orders are associated with their respective users.

## Getting Started

### Prerequisites

Make sure you have installed:

- Git
- Docker Desktop
- Docker Compose

### 1. Clone the repository

```bash
git clone https://github.com/Ykub17/book-library.git
cd book-library
```

### 2. Configure environment variables

Create your local environment file:

```bash
cp .env.template .env
```

Generate a JWT secret:

```bash
openssl rand -base64 32
```

Open `.env` and configure the variables:

```env
MYSQLDB_DATABASE=book_library
MYSQLDB_USER=book_user
MYSQLDB_PASSWORD=your_database_password
MYSQLDB_ROOT_PASSWORD=your_root_password
JWT_SECRET=paste_generated_secret_here
JWT_EXPIRATION=900000
```

Use your own passwords and generated JWT secret. Do not commit `.env` or expose production secrets.

### 3. Start the application

Build and start the application and MySQL database:

```bash
docker compose up --build
```

Docker Compose starts the database and waits for its health check before starting the application.

The API will be available at:

`http://localhost:8080/api`

### 4. API documentation

Swagger UI:

`http://localhost:8080/api/swagger-ui.html`

OpenAPI specification:

`http://localhost:8080/api/v3/api-docs`

### 5. Database access

MySQL is exposed on port `3307` on the host machine.

The database runs inside Docker on port `3306`.

### 6. Stop the application

```bash
docker compose down
```

To stop the containers and remove the database volume:

```bash
docker compose down -v
```

**Warning:** The second command permanently removes the database data stored in the Docker volume.

## Running Tests

The project includes unit and integration tests.

Integration tests use Testcontainers to run against a real MySQL container instead of relying on mocked database behavior.

Run the complete verification lifecycle:

```bash
mvn clean verify
```

This executes the test suite, Checkstyle validation, and JaCoCo coverage report generation.

The JaCoCo report is generated at:

`target/site/jacoco/index.html`

Docker must be running when executing integration tests that use Testcontainers.

## Technical Challenges and Solutions

Some of the important engineering tasks addressed during development:

- **JWT authentication:** Implemented token generation, validation, and request authentication using Spring Security.
- **Role-based authorization:** Restricted administrative operations to users with the ADMIN role.
- **Entity relationships:** Designed relationships between books, categories, users, shopping carts, and orders using JPA.
- **Database migrations:** Used Liquibase to manage schema changes without modifying previously applied migrations.
- **Soft deletion:** Implemented logical deletion to preserve records while excluding deleted entities from regular queries.
- **Integration testing:** Configured Testcontainers with MySQL to verify application behavior against a real database.
- **Code quality:** Added Checkstyle and JaCoCo to validate coding standards and monitor test coverage.

## Demo

A short video demonstrating the application:

**Loom Demo:** [Add your Loom video link here]

(https://drive.google.com/file/d/1Y05dC9QYPnnp2FuRqe4QAvCszahHi6-l/view?usp=sharing)

## Author

**Yaroslav Kurmaiev**

GitHub: [Ykub17](https://github.com/Ykub17)

---

*This project was developed as a backend portfolio project to demonstrate practical Java and Spring Boot development skills.*
