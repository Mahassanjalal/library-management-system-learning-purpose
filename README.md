# 📚 Library Management System

A comprehensive, full-stack Library Management System built with **Spring Boot 4.0** and **Angular 21**. This application provides complete library operations management including book cataloging, user management, borrowing/reservation systems, fine management, and multi-branch support.

---

## 📑 Table of Contents

- [Features Overview](#-features-overview)
- [Technology Stack](#-technology-stack)
- [Architecture](#-architecture)
- [Prerequisites](#-prerequisites)
- [Quick Start](#-quick-start)
- [Development Setup](#-development-setup)
- [Build & Deployment](#-build--deployment)
- [API Documentation](#-api-documentation)
- [Database Schema](#-database-schema)
- [Feature Details](#-feature-details)
- [Security](#-security)
- [Configuration](#-configuration)
- [Testing](#-testing)
- [Extending the Application](#-extending-the-application)
- [Troubleshooting](#-troubleshooting)
- [Further Resources](#-further-resources)

---

## 🌟 Features Overview

### Core Library Features
| Feature | Description |
|---------|-------------|
| 📖 **Book Management** | Complete CRUD operations for books with ISBN, author, publisher, edition, language support |
| 👥 **User Management** | User registration, profiles, membership tracking |
| 📋 **Borrowing System** | Track book borrowings with due dates and return tracking |
| 📅 **Reservation System** | Allow users to reserve books |
| 💰 **Fine Management** | Automatic fine calculation and payment status tracking |
| 🏢 **Multi-Branch Support** | Manage multiple library branches |
| 📦 **Book Copies** | Track individual book copies across branches |
| 🎉 **Library Events** | Organize and manage library events |
| ✍️ **Author Management** | Maintain author database with book associations |
| 🏭 **Publisher Management** | Publisher database management |
| 📂 **Category Management** | Organize books by categories |
| 👨‍💼 **Staff Management** | Manage library staff with roles |

### Security & Authentication
| Feature | Description |
|---------|-------------|
| 🔐 **JWT Authentication** | Secure token-based authentication |
| 🔄 **Refresh Tokens** | Automatic token refresh for seamless experience |
| 🌐 **Social Login** | Google and Facebook OAuth integration |
| 🔑 **Password Reset** | Email-based password reset flow |
| 👮 **Role-Based Access** | USER and ADMIN roles with granular permissions |

---

## 🛠 Technology Stack

### Backend
| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Programming Language |
| Spring Boot | 4.0.1 | Application Framework |
| Spring Security | Latest | Authentication & Authorization |
| Spring Data JPA | Latest | Data Persistence |
| PostgreSQL | 14 | Database |
| Liquibase | 5.0.1 | Database Migration |
| Lombok | 1.18.42 | Code Generation |
| JWT (java-jwt) | 4.5.0 | Token Management |
| SpringDoc OpenAPI | 3.0.0 | API Documentation |
| Thymeleaf | Latest | Email Templates |

### Frontend
| Technology | Version | Purpose |
|------------|---------|---------|
| Angular | 21.0.4 | Frontend Framework |
| TypeScript | 5.9.3 | Programming Language |
| Tailwind CSS | 4.1.18 | Styling |
| RxJS | 7.8.2 | Reactive Programming |
| Flatpickr | 4.6.13 | Date Picker |

### DevOps & Tools
| Technology | Purpose |
|------------|---------|
| Docker | Containerization |
| Maven | Build Tool |
| Node.js 24 | Frontend Build |

---

## 🏗 Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        Frontend (Angular 21)                     │
│  ┌──────────┬──────────┬──────────┬──────────┬──────────────┐  │
│  │  Books   │  Users   │ Borrowing│ Security │   Events     │  │
│  │  Module  │  Module  │  Module  │  Module  │   Module     │  │
│  └──────────┴──────────┴──────────┴──────────┴──────────────┘  │
└─────────────────────────┬───────────────────────────────────────┘
                          │ HTTP/REST
┌─────────────────────────▼───────────────────────────────────────┐
│                    Backend (Spring Boot 4.0)                     │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │                   REST Controllers                        │  │
│  │  Authentication, Book, User, Borrowing, Fine, Branch...  │  │
│  └──────────────────────────��─────���─────────────────────────┘  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │                    Service Layer                          │  │
│  │  Business Logic, Validation, Event Publishing             │  │
│  └──────────────────────────────────────────────────────────┘  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │                   Repository Layer                        │  │
│  │            Spring Data JPA Repositories                   │  │
│  └──────────────────────────────────────────────────────────┘  │
└─────────────────────────┬───────────────────────────────────────┘
                          │ JPA/Hibernate
┌─────────────────────────▼───────────────────────────────────────┐
│                    PostgreSQL Database                           │
│  Tables: users, books, borrowings, reservations, fines, etc.    │
└─────────────────────────────────────────────────────────────────┘
```

### Project Structure

```
library-management/
├── src/
│   ├── main/
│   │   ├── java/io/bootify/library_management/
│   │   │   ├── config/           # Configuration classes
│   │   │   ├── controller/       # MVC Controllers (if any)
│   │   │   ├── domain/           # JPA Entities
│   │   │   ├── events/           # Application Events
│   │   │   ├── model/            # DTOs and Request/Response models
│   │   │   ���── repos/            # Spring Data Repositories
│   │   │   ├── rest/             # REST API Controllers
│   │   │   ├── service/          # Business Logic Services
│   │   │   └── util/             # Utility classes
│   │   ├── resources/
│   │   │   ├── application.properties
│   │   │   ├── messages.properties
│   │   │   ├── db/changelog/     # Liquibase migrations
│   │   │   └── templates/mails/  # Email templates
│   │   └── webapp/               # Angular Frontend
│   │       ├── app/
│   │       │   ├── author/       # Author module
│   │       │   ├── book/         # Book module
│   │       │   ├── book-copy/    # Book copy module
│   │       │   ├── borrowing/    # Borrowing module
│   │       │   ├── branch/       # Branch module
│   │       │   ├── category/     # Category module
│   │       │   ├── common/       # Shared components
│   │       │   ├── error/        # Error handling
│   │       │   ├── fine/         # Fine module
│   │       │   ├── home/         # Home page
│   │       │   ├── library-event/# Events module
│   │       │   ├── publisher/    # Publisher module
│   │       │   ├── reservation/  # Reservation module
│   │       │   ├── security/     # Authentication
│   │       │   ├── staff/        # Staff module
│   │       │   └── user/         # User module
│   │       └── environments/     # Environment configs
│   └── test/                     # Test classes
├── docker-compose.yml            # Docker services
├── pom.xml                       # Maven configuration
├── package.json                  # npm dependencies
├── angular.json                  # Angular configuration
└── tsconfig.json                 # TypeScript configuration
```

---

## 📋 Prerequisites

Before running the application, ensure you have the following installed:

| Requirement | Version | Download |
|-------------|---------|----------|
| Java JDK | 21+ | [Download](https://adoptium.net/) |
| Node.js | 24+ | [Download](https://nodejs.org/) |
| Docker | Latest | [Download](https://www.docker.com/get-started/) |
| Maven | 3.8+ | [Download](https://maven.apache.org/) (or use included `mvnw`) |
| Git | Latest | [Download](https://git-scm.com/) |

### IDE Recommendations
- **IntelliJ IDEA** (recommended) with Lombok plugin
- **VS Code** with Java Extension Pack

---

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <repository-url>
cd library-management
```

### 2. Start Database (Docker)
```bash
docker compose up -d
```
This starts PostgreSQL on port `5433` with:
- Database: `library-management`
- Username: `postgres`
- Password: `P4ssword!`

### 3. Install Frontend Dependencies
```bash
npm install -g @angular/cli
npm install
```

### 4. Start Backend (Development)
```bash
# Windows
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local

# Linux/Mac
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

### 5. Start Frontend (Development)
```bash
ng serve
```

### 6. Access the Application
- **Frontend**: http://localhost:4200
- **Backend API**: http://localhost:8080
- **API Documentation**: http://localhost:8080/swagger-ui.html

---

## 💻 Development Setup

### Setting Up Local Development Profile

1. Create `src/main/resources/application-local.properties`:
```properties
# Override settings for local development
spring.datasource.url=jdbc:postgresql://localhost:5433/library-management
spring.datasource.username=postgres
spring.datasource.password=P4ssword!

# Email (use MailHog or similar for testing)
spring.mail.host=localhost
spring.mail.port=1025

# OAuth (optional for local development)
app.google.client-id=your-google-client-id
app.google.client-secret=your-google-client-secret
app.facebook.client-id=your-facebook-client-id
app.facebook.client-secret=your-facebook-client-secret
```

2. Configure IntelliJ IDEA:
   - Go to Run/Debug Configurations
   - Add VM options: `-Dspring.profiles.active=local`
   - Enable annotation processing for Lombok

### Frontend Development

```bash
# Start development server with hot reload
ng serve

# Run unit tests
ng test

# Run tests once (for CI)
ng test --watch false

# Build for production
ng build --configuration production

# Generate new component
ng generate component module-name/component-name

# Extract i18n messages
ng extract-i18n --format=json
```

### Backend Development

```bash
# Run application
mvnw spring-boot:run

# Run tests
mvnw test

# Build without tests
mvnw clean package -DskipTests

# Generate Liquibase diff
mvnw liquibase:diff
```

---

## 🏭 Build & Deployment

### Building for Production

#### 1. Build Backend + Frontend
```bash
# Build the complete application
mvnw clean package

# The JAR file will be at: target/library-management-0.0.1-SNAPSHOT.jar
```

#### 2. Run Production Build
```bash
java -Dspring.profiles.active=production -jar ./target/library-management-0.0.1-SNAPSHOT.jar
```

### Docker Deployment

#### Build Docker Image
```bash
mvnw spring-boot:build-image -Dspring-boot.build-image.imageName=io.bootify/library-management
```

#### Run with Docker Compose (Production)
Create a `docker-compose.production.yml`:
```yaml
services:
  postgres:
    image: postgres:14-alpine
    environment:
      - POSTGRES_DB=library-management
      - POSTGRES_USER=postgres
      - POSTGRES_PASSWORD=${DB_PASSWORD}
    volumes:
      - postgres_data:/var/lib/postgresql/data
    networks:
      - library-network

  app:
    image: io.bootify/library-management
    environment:
      - SPRING_PROFILES_ACTIVE=production
      - JDBC_DATABASE_URL=jdbc:postgresql://postgres:5432/library-management
      - JDBC_DATABASE_USERNAME=postgres
      - JDBC_DATABASE_PASSWORD=${DB_PASSWORD}
      - JWT_SECRET=${JWT_SECRET}
      - SMTP_HOST=${SMTP_HOST}
      - SMTP_USERNAME=${SMTP_USERNAME}
      - SMTP_PASSWORD=${SMTP_PASSWORD}
    ports:
      - "8080:8080"
    depends_on:
      - postgres
    networks:
      - library-network

volumes:
  postgres_data:

networks:
  library-network:
```

Run with:
```bash
docker compose -f docker-compose.production.yml up -d
```

### Cloud Deployment

#### AWS Elastic Beanstalk
1. Create an Elastic Beanstalk environment with Java 21
2. Configure RDS PostgreSQL
3. Set environment variables
4. Deploy the JAR file

#### Heroku
```bash
# Login to Heroku
heroku login

# Create app
heroku create library-management-app

# Add PostgreSQL
heroku addons:create heroku-postgresql:hobby-dev

# Set environment variables
heroku config:set SPRING_PROFILES_ACTIVE=production
heroku config:set JWT_SECRET=your-secret-key

# Deploy
git push heroku main
```

#### Kubernetes
Create Kubernetes manifests for deployment, service, configmap, and secrets.

---

## 📖 API Documentation

### Authentication Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/authenticate` | Login with email/password | No |
| POST | `/refresh` | Refresh access token | No |
| POST | `/register` | Register new user | No |
| POST | `/authenticateGoogle` | Login with Google | No |
| POST | `/authenticateFacebook` | Login with Facebook | No |
| POST | `/passwordReset/start` | Request password reset | No |
| GET | `/passwordReset/validate` | Validate reset token | No |
| POST | `/passwordReset/complete` | Complete password reset | No |

### Book Management

| Method | Endpoint | Description | Roles |
|--------|----------|-------------|-------|
| GET | `/api/books` | Get all books | USER, ADMIN |
| GET | `/api/books/{id}` | Get book by ID | USER, ADMIN |
| POST | `/api/books` | Create new book | USER, ADMIN |
| PUT | `/api/books/{id}` | Update book | USER, ADMIN |
| DELETE | `/api/books/{id}` | Delete book | USER, ADMIN |

### User Management

| Method | Endpoint | Description | Roles |
|--------|----------|-------------|-------|
| GET | `/api/users` | Get all users | ADMIN |
| GET | `/api/users/{id}` | Get user by ID | ADMIN |
| POST | `/api/users` | Create user | ADMIN |
| PUT | `/api/users/{id}` | Update user | ADMIN |
| DELETE | `/api/users/{id}` | Delete user | ADMIN |

### Borrowing Management

| Method | Endpoint | Description | Roles |
|--------|----------|-------------|-------|
| GET | `/api/borrowings` | Get all borrowings | USER, ADMIN |
| GET | `/api/borrowings/{id}` | Get borrowing by ID | USER, ADMIN |
| POST | `/api/borrowings` | Create borrowing | USER, ADMIN |
| PUT | `/api/borrowings/{id}` | Update borrowing | USER, ADMIN |
| DELETE | `/api/borrowings/{id}` | Delete borrowing | USER, ADMIN |

### Additional Endpoints

Similar CRUD operations are available for:
- `/api/reservations` - Reservation management
- `/api/fines` - Fine management
- `/api/branches` - Branch management (ADMIN only)
- `/api/bookCopies` - Book copy management
- `/api/libraryEvents` - Event management (ADMIN only)
- `/api/authors` - Author management
- `/api/publishers` - Publisher management
- `/api/categories` - Category management
- `/api/staffs` - Staff management

### Swagger Documentation

Access interactive API documentation at:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

> **Note**: Swagger UI requires USER or ADMIN authentication

---

## 🗄 Database Schema

### Entity Relationship Diagram

```
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│   app_users  │────<│  borrowings  │>────│    books     │
└──────────────┘     └──────────────┘     └──────────────┘
       │                    │                    │
       │              ┌─────┴─────┐              │
       │              │           │              │
       ▼              ▼           │              ▼
┌──────────────┐ ┌──────────────┐ │     ┌──────────────┐
│  reservations│ │    fines     │ │     │  categories  │
└──────────────┘ └──────────────┘ │     └──────────────┘
       │                          │              │
       └──────────────────────────┼──────────────┘
                                  │
                           ┌──────┴──────┐
                           │             │
                    ┌──────────────┐ ┌──────────────┐
                    │  book_copies │ │   authors    │
                    └──────────────┘ └──────────────┘
                           │
                    ┌──────────────┐
                    │   branches   │
                    └──────────────┘
                           │
                    ┌──────────────┐
                    │library_events│
                    └──────────────┘
```

### Main Tables

| Table | Description |
|-------|-------------|
| `app_users` | User accounts with authentication data |
| `books` | Book catalog with metadata |
| `borrowings` | Book borrowing records |
| `reservations` | Book reservation records |
| `fines` | Fine records for overdue books |
| `branches` | Library branch locations |
| `book_copies` | Individual book copies per branch |
| `categories` | Book categories |
| `authors` | Author information |
| `publishers` | Publisher information |
| `staffs` | Library staff records |
| `library_events` | Library events per branch |
| `refresh_tokens` | JWT refresh tokens |
| `addresses` | User address records |
| `book_authors` | Many-to-many: books ↔ authors |
| `book_categories` | Many-to-many: books ↔ categories |

### Database Migrations

Migrations are managed by Liquibase. Files are located in:
`src/main/resources/db/changelog/`

| File | Description |
|------|-------------|
| `db.changelog-master.yaml` | Master changelog file |
| `001-initial-schema.yaml` | Initial database schema |
| `002-create-address-table.yaml` | Address table migration |
| `003-email-unique.yaml` | Email uniqueness constraint |

To create a new migration:
```bash
mvnw liquibase:diff
```

---

## 🔒 Feature Details

### 1. Book Management

**Domain Entity**: `Book.java`

Books are the central entity of the library system. Each book contains:

| Field | Type | Description |
|-------|------|-------------|
| `bookId` | Integer | Unique identifier (auto-generated) |
| `title` | String | Book title (required) |
| `isbn` | String | 13-character ISBN (required) |
| `author` | String | Primary author name |
| `publisher` | String | Publisher name |
| `yearOfPublication` | Integer | Publication year |
| `numberOfCopies` | Integer | Total copies owned |
| `availableCopies` | Integer | Currently available copies |
| `edition` | String | Book edition |
| `language` | String | Language of the book |
| `description` | Text | Book description |
| `category` | Category | Primary category |
| `bookAuthorAuthors` | Set<Author> | Multiple authors (many-to-many) |
| `bookCategoryCategories` | Set<Category> | Multiple categories (many-to-many) |

**Features**:
- Full CRUD operations
- Category-based organization
- Multiple author support
- Multiple category support
- Track total and available copies

### 2. User Management

**Domain Entity**: `User.java`

Users can be library members or administrators:

| Field | Type | Description |
|-------|------|-------------|
| `userId` | Integer | Unique identifier |
| `firstName` | String | First name (required) |
| `lastName` | String | Last name (required) |
| `email` | String | Email address (unique, required) |
| `password` | String | BCrypt hashed password |
| `phoneNumber` | String | Contact number |
| `userType` | UserType | USER or ADMIN |
| `membershipDate` | LocalDate | Membership start date |
| `externalId` | String | Social login ID |
| `loginType` | String | direct/google/facebook |
| `resetUid` | UUID | Password reset token |
| `userAddresses` | Set<Address> | User addresses |

**User Types**:
- `USER`: Regular library member
- `ADMIN`: Administrator with full access

### 3. Borrowing System

**Domain Entity**: `Borrowing.java`

Tracks book loans to users:

| Field | Type | Description |
|-------|------|-------------|
| `borrowingId` | Integer | Unique identifier |
| `borrowDate` | LocalDate | Date borrowed |
| `dueDate` | LocalDate | Return deadline |
| `returnDate` | LocalDate | Actual return date |
| `status` | String | BORROWED/RETURNED/OVERDUE |
| `user` | User | Borrowing user |
| `book` | Book | Borrowed book |

**Workflow**:
1. User requests to borrow a book
2. System creates borrowing with borrow date and due date
3. Upon return, return date is recorded
4. Overdue borrowings may trigger fine creation

### 4. Reservation System

**Domain Entity**: `Reservation.java`

Allows users to reserve books:

| Field | Type | Description |
|-------|------|-------------|
| `reservationId` | Integer | Unique identifier |
| `reservationDate` | LocalDate | Date reserved |
| `status` | String | PENDING/FULFILLED/CANCELLED |
| `user` | User | Reserving user |
| `book` | Book | Reserved book |

### 5. Fine Management

**Domain Entity**: `Fine.java`

Manages fines for overdue books:

| Field | Type | Description |
|-------|------|-------------|
| `fineId` | Integer | Unique identifier |
| `fineAmount` | BigDecimal | Fine amount (10,2 precision) |
| `fineDate` | LocalDate | Date fine was issued |
| `paymentStatus` | String | UNPAID/PAID |
| `user` | User | User who owes fine |
| `borrowing` | Borrowing | Related borrowing |

### 6. Branch Management

**Domain Entity**: `Branch.java`

Supports multi-branch library systems:

| Field | Type | Description |
|-------|------|-------------|
| `branchId` | Integer | Unique identifier |
| `branchName` | String | Branch name (required) |
| `address` | Text | Branch address |
| `email` | String | Contact email |
| `phoneNumber` | String | Contact phone |

### 7. Book Copy Management

**Domain Entity**: `BookCopy.java`

Tracks individual copies of books:

| Field | Type | Description |
|-------|------|-------------|
| `copyId` | Integer | Unique identifier |
| `status` | String | AVAILABLE/BORROWED/DAMAGED |
| `book` | Book | Parent book |
| `branch` | Branch | Location branch |

### 8. Library Events

**Domain Entity**: `LibraryEvent.java`

Manages library events:

| Field | Type | Description |
|-------|------|-------------|
| `eventId` | Integer | Unique identifier |
| `eventName` | String | Event name (required) |
| `eventDate` | LocalDate | Event date (required) |
| `description` | Text | Event description |
| `branch` | Branch | Hosting branch |

### 9. Author Management

**Domain Entity**: `Author.java`

Maintains author database:

| Field | Type | Description |
|-------|------|-------------|
| `authorId` | Integer | Unique identifier |
| `name` | String | Author name (required) |

### 10. Publisher Management

**Domain Entity**: `Publisher.java`

Manages publisher information:

| Field | Type | Description |
|-------|------|-------------|
| `publisherId` | Integer | Unique identifier |
| `name` | String | Publisher name (required) |
| `address` | Text | Publisher address |
| `email` | String | Contact email |
| `phone` | String | Contact phone |

### 11. Category Management

**Domain Entity**: `Category.java`

Organizes books by categories:

| Field | Type | Description |
|-------|------|-------------|
| `categoryId` | Integer | Unique identifier |
| `categoryName` | String | Category name (required) |

### 12. Staff Management

**Domain Entity**: `Staff.java`

Manages library staff:

| Field | Type | Description |
|-------|------|-------------|
| `staffId` | Integer | Unique identifier |
| `role` | String | Staff role (required) |
| `employmentDate` | LocalDate | Employment start date |
| `user` | User | Associated user account |

---

## 🔐 Security

### JWT Authentication Flow

```
┌──────────┐                    ┌──────────┐                    ┌──────────┐
│  Client  │                    │  Server  │                    │    DB    │
└────┬─────┘                    └────┬─────┘                    └────┬─────┘
     │  1. POST /authenticate        │                               │
     │  {email, password}            │                               │
     ├──────────────────────────────>│                               │
     │                               │  2. Validate credentials      │
     │                               ├──────────────────────────────>│
     │                               │                               │
     │                               │<──────────────────────────────┤
     │  3. Return tokens             │                               │
     │  {accessToken, refreshToken}  │                               │
     │<──────────────────────────────┤                               │
     │                               │                               │
     │  4. Request with Bearer token │                               │
     │  Authorization: Bearer <token>│                               │
     ├──────────────────────────────>│                               │
     │                               │  5. Validate & process        │
     │                               │                               │
     │  6. Response                  │                               │
     │<──────────────────────────────┤                               │
```

### Token Configuration

| Setting | Value | Description |
|---------|-------|-------------|
| Access Token Expiry | Short-lived | Configurable in JwtTokenService |
| Refresh Token Expiry | Long-lived | Stored in database |
| Token Algorithm | HS256 | HMAC with SHA-256 |

### Password Security

- Passwords are hashed using BCrypt
- Minimum password requirements enforced
- Password reset tokens expire after 1 week

### Role-Based Access Control

| Role | Permissions |
|------|-------------|
| USER | View books, create borrowings/reservations, view own fines |
| ADMIN | Full access to all resources including user management, branches, events |

### Security Headers

The application configures:
- CORS enabled
- CSRF disabled (stateless JWT)
- Frame options set to same origin
- Stateless session management

### Social Authentication

The application supports:
- **Google OAuth**: Login with Google account
- **Facebook OAuth**: Login with Facebook account

Configuration required in `application.properties`:
```properties
app.google.client-id=${GOOGLE_CLIENT_ID}
app.google.client-secret=${GOOGLE_CLIENT_SECRET}
app.facebook.client-id=${FACEBOOK_CLIENT_ID}
app.facebook.client-secret=${FACEBOOK_CLIENT_SECRET}
```

---

## ⚙️ Configuration

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `JDBC_DATABASE_URL` | Database connection URL | `jdbc:postgresql://localhost:5433/library-management` |
| `JDBC_DATABASE_USERNAME` | Database username | `postgres` |
| `JDBC_DATABASE_PASSWORD` | Database password | Required |
| `JWT_SECRET` | JWT signing key | Required for production |
| `SMTP_HOST` | SMTP server host | `email-smtp.eu-central-1.amazonaws.com` |
| `SMTP_USERNAME` | SMTP username | Required |
| `SMTP_PASSWORD` | SMTP password | Required |
| `BASE_HOST` | Application base URL | `http://localhost:4200` |
| `GOOGLE_CLIENT_ID` | Google OAuth client ID | Optional |
| `GOOGLE_CLIENT_SECRET` | Google OAuth client secret | Optional |
| `FACEBOOK_CLIENT_ID` | Facebook OAuth client ID | Optional |
| `FACEBOOK_CLIENT_SECRET` | Facebook OAuth client secret | Optional |

### Application Properties

Key configuration in `application.properties`:

```properties
# Database
spring.datasource.url=${JDBC_DATABASE_URL}
spring.datasource.hikari.maximum-pool-size=10

# JPA
spring.jpa.hibernate.ddl-auto=none
spring.jpa.open-in-view=false

# Liquibase
spring.liquibase.enabled=true
spring.liquibase.change-log=classpath:/db/changelog/db.changelog-master.yaml

# Mail
spring.mail.port=587
spring.mail.properties.mail.smtp.starttls.enable=true

# JWT
jwt.secret=${JWT_SECRET:your-default-secret}
```

### Frontend Configuration

Development: `src/main/webapp/environments/environment.development.ts`
Production: `src/main/webapp/environments/environment.ts`

```typescript
export const environment = {
  production: false,
  apiPath: '/api',
  googleClientId: 'your-google-client-id',
  facebookClientId: 'your-facebook-client-id'
};
```

---

## 🧪 Testing

### Backend Tests

```bash
# Run all tests
mvnw test

# Run specific test class
mvnw test -Dtest=BookServiceTest

# Run with coverage
mvnw test jacoco:report
```

Test files are located in `src/test/java/io/bootify/library_management/`

### Frontend Tests

```bash
# Run tests in watch mode
ng test

# Run tests once (for CI)
ng test --watch false

# Run tests with coverage
ng test --code-coverage
```

### Integration Testing

For integration tests, use the `@SpringBootTest` annotation with test containers:

```java
@SpringBootTest
@Testcontainers
class BookServiceIntegrationTest {
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:14-alpine");
    
    // Test methods...
}
```

---

## 🔧 Extending the Application

### Adding a New Entity

1. **Create Domain Entity** (`src/main/java/.../domain/`)
```java
@Entity
@Table(name = "Reviews")
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "primary_sequence")
    private Integer reviewId;
    
    @Column(nullable = false)
    private String content;
    
    @Column(nullable = false)
    private Integer rating;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id")
    private Book book;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    @CreatedDate
    private OffsetDateTime dateCreated;
    
    @LastModifiedDate
    private OffsetDateTime lastUpdated;
}
```

2. **Create DTO** (`src/main/java/.../model/`)
```java
@Getter @Setter
public class ReviewDTO {
    private Integer reviewId;
    @NotNull @Size(max = 1000)
    private String content;
    @NotNull @Min(1) @Max(5)
    private Integer rating;
    private Integer book;
    private Integer user;
}
```

3. **Create Repository** (`src/main/java/.../repos/`)
```java
public interface ReviewRepository extends JpaRepository<Review, Integer> {
    List<Review> findByBookBookId(Integer bookId);
    List<Review> findByUserUserId(Integer userId);
}
```

4. **Create Service** (`src/main/java/.../service/`)
```java
@Service
public class ReviewService {
    // Implement CRUD operations and business logic
}
```

5. **Create REST Controller** (`src/main/java/.../rest/`)
```java
@RestController
@RequestMapping(value = "/api/reviews", produces = MediaType.APPLICATION_JSON_VALUE)
@PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
@SecurityRequirement(name = "bearer-jwt")
public class ReviewResource {
    // Implement REST endpoints
}
```

6. **Create Liquibase Migration**
```yaml
databaseChangeLog:
- changeSet:
    id: 004-create-reviews-table
    author: developer
    changes:
    - createTable:
        tableName: reviews
        columns:
        - column:
            name: review_id
            type: INTEGER
            constraints:
              primaryKey: true
        # ... more columns
```

7. **Create Angular Components**
```bash
ng generate component review/review-list
ng generate component review/review-add
ng generate component review/review-edit
ng generate service review/review
```

### Adding a New Feature: Book Search

1. **Add Repository Method**
```java
public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByIsbn(String isbn);
    List<Book> findByCategoryCategoryId(Integer categoryId);
    
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:keyword% OR b.author LIKE %:keyword%")
    List<Book> searchBooks(@Param("keyword") String keyword);
}
```

2. **Add Service Method**
```java
public List<BookDTO> searchBooks(String keyword) {
    return bookRepository.searchBooks(keyword)
        .stream()
        .map(book -> mapToDTO(book, new BookDTO()))
        .toList();
}
```

3. **Add REST Endpoint**
```java
@GetMapping("/search")
public ResponseEntity<List<BookDTO>> searchBooks(@RequestParam String keyword) {
    return ResponseEntity.ok(bookService.searchBooks(keyword));
}
```

### Implementing Email Notifications

1. **Create Email Service Method**
```java
@Service
public class MailService {
    public void sendBorrowingReminder(User user, Borrowing borrowing) {
        String content = WebUtils.renderTemplate("/mails/borrowingReminder", 
            Map.of("user", user, "borrowing", borrowing));
        sendMail(user.getEmail(), "Book Due Reminder", content);
    }
}
```

2. **Create Email Template** (`src/main/resources/templates/mails/borrowingReminder.html`)
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<body>
    <h2>Book Due Reminder</h2>
    <p>Dear <span th:text="${user.firstName}">User</span>,</p>
    <p>Your borrowed book is due on <span th:text="${borrowing.dueDate}">Date</span>.</p>
</body>
</html>
```

3. **Schedule Notifications**
```java
@Component
public class BorrowingScheduler {
    @Scheduled(cron = "0 0 8 * * *") // Run daily at 8 AM
    public void sendDueReminders() {
        // Find borrowings due tomorrow and send reminders
    }
}
```

### Adding Pagination

1. **Update Service**
```java
public Page<BookDTO> findAll(Pageable pageable) {
    return bookRepository.findAll(pageable)
        .map(book -> mapToDTO(book, new BookDTO()));
}
```

2. **Update Controller**
```java
@GetMapping
public ResponseEntity<Page<BookDTO>> getAllBooks(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "bookId") String sortBy) {
    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
    return ResponseEntity.ok(bookService.findAll(pageable));
}
```

---

## ❓ Troubleshooting

### Common Issues

#### Database Connection Failed
```
Error: Connection to localhost:5433 refused
```
**Solution**: Ensure Docker is running and execute `docker compose up -d`

#### Lombok Not Working
```
Error: Cannot find symbol - getter/setter methods
```
**Solution**: 
1. Install Lombok plugin in your IDE
2. Enable annotation processing in IDE settings

#### Angular Build Fails
```
Error: Node Sass could not find a binding
```
**Solution**: 
```bash
npm rebuild node-sass
# or
npm install
```

#### JWT Token Invalid
```
Error: 401 Unauthorized
```
**Solution**: 
1. Check if the token has expired
2. Verify JWT_SECRET matches between requests
3. Ensure the Bearer prefix is included

#### Migration Failed
```
Error: Liquibase validation failed
```
**Solution**:
```bash
# Reset checksums (use with caution)
mvnw liquibase:clearCheckSums
```

### Logs

Enable detailed logging in `application.properties`:
```properties
logging.level.io.bootify=DEBUG
logging.level.org.springframework.security=DEBUG
logging.level.org.hibernate.SQL=DEBUG
logging.level.liquibase=DEBUG
```

---

## 📚 Further Resources

### Documentation
- [Maven Documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/reference/jpa.html)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [Angular Documentation](https://angular.dev/)
- [Angular CLI](https://angular.dev/tools/cli)
- [Tailwind CSS](https://tailwindcss.com/)
- [Liquibase Documentation](https://docs.liquibase.com/)

### Tutorials
- [Learn Angular](https://angular.dev/tutorials/learn-angular)
- [Spring Security JWT Tutorial](https://www.baeldung.com/spring-security-jwt)
- [Docker Compose Tutorial](https://docs.docker.com/compose/gettingstarted/)

### Tools
- [Swagger Editor](https://editor.swagger.io/)
- [Postman](https://www.postman.com/)
- [pgAdmin](https://www.pgadmin.org/)

---

## 📄 License

This project was created with [Bootify.io](https://bootify.io/).

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📧 Support

For issues and feature requests, please create an issue in the repository.

---

*Last updated: January 2026*
