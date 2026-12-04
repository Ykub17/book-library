# Book Library API

A RESTful API for an online book store built with Java, Spring Boot, Spring Data JPA, Spring Security, JWT and MySQL.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL 8
- Liquibase
- Maven
- Docker and Docker Compose

## Requirements

- Docker Desktop
- Docker Compose

## Configuration

1. Clone the repository.
2. Create an environment file:

   ```bash
   cp .env.template .env
   ```

3. Configure the required environment variables in `.env`:

   - `MYSQLDB_DATABASE`
   - `MYSQLDB_USER`
   - `MYSQLDB_PASSWORD`
   - `MYSQLDB_ROOT_PASSWORD`
   - `JWT_SECRET`
   - `JWT_EXPIRATION`

## Running the Application

Build and start the application and MySQL database using Docker Compose:

```bash
docker compose up --build
```

The API will be available at:

`http://localhost:8080/api`

Swagger UI:

`http://localhost:8080/api/swagger-ui.html`

MySQL is exposed on port `3307`.

## Stopping the Application

Stop the containers:

```bash
docker compose down
```

To stop the containers and remove the database volume:

```bash
docker compose down -v
```

**Warning:** The second command deletes all data stored in the Docker database volume.
# Book Library API

A RESTful API for an online book store built with Java, Spring Boot, Spring Data JPA, Spring Security, JWT and MySQL.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL 8
- Liquibase
- Maven
- Docker and Docker Compose

## Requirements

- Docker Desktop
- Docker Compose

## Configuration

1. Clone the repository.
2. Create an environment file:

   ```bash
   cp .env.template .env
   ```

3. Configure the required environment variables in `.env`:

   - `MYSQLDB_DATABASE`
   - `MYSQLDB_USER`
   - `MYSQLDB_PASSWORD`
   - `MYSQLDB_ROOT_PASSWORD`
   - `JWT_SECRET`
   - `JWT_EXPIRATION`

## Running the Application

Build and start the application and MySQL database using Docker Compose:

```bash
docker compose up --build
```

The API will be available at:

`http://localhost:8080/api`

Swagger UI:

`http://localhost:8080/api/swagger-ui.html`

MySQL is exposed on port `3307`.

## Stopping the Application

Stop the containers:

```bash
docker compose down
```

To stop the containers and remove the database volume:

```bash
docker compose down -v
```

**Warning:** The second command deletes all data stored in the Docker database volume.

