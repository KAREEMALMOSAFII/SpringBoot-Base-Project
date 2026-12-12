# Spring Boot Base Project

[![CI](https://github.com/KAREEMALMOSAFII/springboot-base-project/actions/workflows/ci.yml/badge.svg)](https://github.com/KAREEMALMOSAFII/springboot-base-project/actions/workflows/ci.yml) [![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A starting point for Spring Boot 3 REST services. It collects the building blocks I kept rewriting in backend projects: JWT security, a Redis cache setup, password rules, PayPal checkout, email sending and a central exception handler, already wired together on Java 17.

It was extracted from a larger application, so read the **Status** section before relying on a piece.

## Stack

Java 17, Spring Boot 3.2, Spring Security, Spring Data JPA, PostgreSQL, Redis, Resilience4j, Passay, springdoc OpenAPI, Log4j2, Maven.

## What is in it

| Building block | Where | State |
| --- | --- | --- |
| JWT authentication: HS256 tokens, request filter, stateless security config, logout handler | `ManagingPackage/Security/Config`, `Security/Token` | Active |
| Password rules with Passay: 8 to 61 characters, upper and lower case, a digit, a symbol, no spaces, no 5-character sequences. Use it with `@ValidPassword` | `ManagingPackage/Validator`, `annotation` | Active |
| Central exception handling (`@RestControllerAdvice`) returning one JSON error shape | `ManagingPackage/ExceptionHandler`, `exception` | Active |
| PayPal checkout: create, success, cancel and error endpoints | `ManagingPackage/Paypal` | Active (sandbox) |
| Email sending (`POST /mail/send/{mail}`) | `ManagingPackage/email` | Active |
| Swagger UI and OpenAPI docs | `Security/Config/OpenApiConfig` | Active |
| Redis cache configuration with `@EnableCaching` | `ManagingPackage/Caching` | Ready, no `@Cacheable` use yet |
| Login rate limiter: 5 requests per minute, then a one-minute block (Resilience4j) | `Security/Config/RateLimiterConfig` | Configured, not attached to an endpoint |

## Status

Be aware of what is not switched on:

- The account service and controller (`SystemPackage/Services/ClientAuthService`, `Controllers/ClientAccountController`) are commented out. They came from the application this template was extracted from, so **register and login endpoints are not exposed yet**. A concrete `Client` entity (extending `BaseUser`) and `ClientRepository` are active, and `UserDetailsService` loads users by email through them. The commented service shows the intended flow: register, email confirmation code, login with rate limiting, token storage.
- The logging aspect (`Aspect/AspectClass`) is commented out as well. [Library_Managment_System](https://github.com/KAREEMALMOSAFII/library-management-system) has a working version.
- `SecurityConfiguration` still lists some URL patterns from the original app (`cities`, `places`, `trips`). Replace them with your own routes.

## Run it

You need JDK 17 and Docker.

```bash
cp .env.example .env              # then fill in the values
docker compose up -d              # PostgreSQL on :5777 and Redis on :6379
set -a; source .env; set +a       # export the same variables for the app
./mvnw spring-boot:run
```

The app starts on port 8070. Swagger UI is at `http://localhost:8070/swagger-ui.html`.

### Configuration

All secrets come from environment variables, so nothing sensitive lives in the repository. `application.properties` has no defaults for them and the app refuses to start until they are set.

| Variable | Purpose |
| --- | --- |
| `DATASOURCE_USERNAME`, `DATASOURCE_PASSWORD` | PostgreSQL user, also used by `docker-compose.yml` |
| `DATABASE_URL` | Optional, defaults to `jdbc:postgresql://localhost:5777/app` |
| `REDIS_PASSWORD`, `REDIS_HOST`, `REDIS_PORT` | Redis connection |
| `JWT_SECRET_KEY` | Base64 key of at least 256 bits: `openssl rand -base64 32` |
| `PAYPAL_CLIENT_ID`, `PAYPAL_CLIENT_SECRET` | PayPal sandbox app credentials |
| `MAIL_USERNAME`, `MAIL_PASSWORD` | SMTP account, for Gmail use an app password |

## Project layout

```
src/main/java/SpringBootStarterProject/
├── SpringBootApplication.java
├── ManagingPackage/            cross-cutting infrastructure
│   ├── Security/               JWT service, filter, config, tokens
│   ├── Caching/                Redis configuration
│   ├── Paypal/                 PayPal config, service, controller
│   ├── email/                  mail service and controller
│   ├── ExceptionHandler/       global error handling
│   ├── Validator/, annotation/ password and object validation
│   └── Aspect/                 logging aspect (commented out)
└── SystemPackage/              the application's own code
    ├── Models/, Repositories/, Requests/
    ├── Services/, Controllers/ (commented out, see Status)
```

`ManagingPackage` is meant to be reused as it is. `SystemPackage` is where a new project puts its own domain.
