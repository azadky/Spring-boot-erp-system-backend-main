# Spring Boot ERP System

A comprehensive Enterprise Resource Planning (ERP) system built with Spring Boot 3.4.2, designed for modern businesses to manage companies, customers, products, and users efficiently.

## Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Getting Started](#getting-started)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [API Documentation](#api-documentation)
- [Security](#security)
- [Database](#database)
- [Contributing](#contributing)
- [License](#license)

## Features

### Core Modules

#### User Management & Authentication
- JWT-based stateless authentication
- Role-Based Access Control (RBAC)
- Fine-grained permission system
- User profile management
- Password encryption with BCrypt
- Token validity: 24 hours (standard), 30 days (remember-me)

#### Company Management
- Complete company profile management
- Multiple address support per company
- Company logo upload functionality
- Contact person management
- Tax number and registration tracking
- Website and email information

#### Customer Management
- Customer type classification (Individual/Business)
- Unique customer code generation
- Tax number and tax office tracking
- Multiple addresses and contacts per customer
- Customer notes and communication history
- Multi-currency support
- Country and city assignments

#### Product Management
- Product catalog with variants/SKUs
- Product type classification (Simple/Bundle/Virtual)
- Product nature definition (Physical/Service)
- Variant attributes and images
- Category management with hierarchical support
- Measurement unit system with conversion rates
- Active/inactive status tracking

#### Location & Reference Data
- Country and city master data
- Multi-currency support
- Hierarchical location data management
- System-wide settings configuration

## Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Framework** | Spring Boot | 3.4.2 |
| **Language** | Java | 17 |
| **Security** | Spring Security + OAuth2 JWT | 3.4.2 |
| **Database** | MySQL | 8.0+ |
| **ORM** | Hibernate/JPA | Latest |
| **Connection Pool** | HikariCP | Latest |
| **Mapping** | MapStruct | 1.6.2 |
| **API Documentation** | SpringDoc OpenAPI | 2.7.0 |
| **Monitoring** | Spring Actuator | 3.4.2 |
| **Build Tool** | Maven | Latest |
| **App Framework** | JHipster | 8.8.0 |

### Key Dependencies
- Spring Data JPA
- Spring Validation
- Spring Mail
- Spring Cache
- Spring Quartz (scheduling)
- MySQL Connector
- Jackson (JSON processing)

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/azadky/Spring-boot-erp-system-backend-main.git
   cd Spring-boot-erp-system-backend-main
   ```

2. **Configure MySQL Database**

   Create a database named `erp`:
   ```sql
   CREATE DATABASE erp CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

3. **Update Database Configuration**

   Edit `src/main/resources/application-dev.yml`:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/erp
       username: your_username
       password: your_password
   ```

4. **Build the project**
   ```bash
   mvn clean install
   ```

5. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   Or with a specific profile:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=dev
   ```

6. **Access the application**
   - API Base URL: `http://localhost:8080/api`
   - Swagger UI: `http://localhost:8080/swagger-ui/index.html`
   - Management Endpoints: `http://localhost:8080/management`

### Default Credentials

The system creates a default admin user on first startup:
- **Username:** `azad`
- **Password:** `azad`

**Important:** Change the default password immediately in production!

## Project Structure

```
erp/
├── src/main/java/org/kilicmarble/erp/
│   ├── bootstrap/              # Initial data loading
│   ├── config/                 # Spring configuration classes
│   ├── domain/                 # JPA entities
│   │   ├── company/           # Company entities
│   │   ├── customer/          # Customer entities
│   │   ├── product/           # Product entities
│   │   └── user/              # User, Role, Permission entities
│   ├── dto/
│   │   ├── request/           # Request DTOs
│   │   └── response/          # Response DTOs
│   ├── repository/            # JPA repositories
│   ├── services/              # Business logic layer
│   │   ├── auth/              # Authentication services
│   │   ├── mapper/            # MapStruct mappers
│   │   └── error/             # Error handling
│   ├── security/              # Security configuration
│   ├── validation/            # Custom validators
│   ├── web/
│   │   ├── filter/            # Web filters
│   │   └── rest/              # REST controllers
│   ├── utils/                 # Utility classes
│   └── handler/               # Exception handlers
├── src/main/resources/
│   ├── application.yml        # Base configuration
│   ├── application-dev.yml    # Development profile
│   ├── application-prod.yml   # Production profile
│   └── static/uploads/        # File uploads directory
└── pom.xml                    # Maven dependencies
```

## Configuration

### Application Profiles

The application supports multiple profiles:

- **dev** - Development environment (default)
- **prod** - Production environment

Activate a profile:
```bash
java -jar erp.jar --spring.profiles.active=prod
```

### Key Configuration Properties

#### File Upload
```yaml
spring:
  servlet:
    multipart:
      max-file-size: 20MB
      max-request-size: 50MB
```

#### Database Connection
```yaml
spring:
  datasource:
    type: com.zaxxer.hikari.HikariDataSource
    url: jdbc:mysql://localhost:3308/erp
    hikari:
      poolName: Hikari
      auto-commit: false
```

#### JWT Security
```yaml
security:
  authentication:
    jwt:
      token-validity-in-seconds: 86400
      token-validity-in-seconds-for-remember-me: 2592000
```

## API Documentation

### Swagger UI

Access interactive API documentation at:
```
http://localhost:8080/swagger-ui/index.html
```

### Main API Endpoints

#### Authentication
```
POST   /api/authenticate           - User login
GET    /api/authenticate           - Check authentication status
```

#### Company Management
```
GET    /api/company                - List all companies (paginated)
GET    /api/company/{id}           - Get company details
POST   /api/company                - Create new company
PUT    /api/company/{id}           - Update company
DELETE /api/company/{id}           - Delete company
PUT    /api/company/change-image/{id} - Update company logo
```

#### Company Addresses
```
GET    /api/company-address        - List company addresses
POST   /api/company-address        - Create address
PUT    /api/company-address/{id}   - Update address
DELETE /api/company-address/{id}   - Delete address
```

#### Company Contacts
```
GET    /api/company-contact        - List company contacts
POST   /api/company-contact        - Create contact
PUT    /api/company-contact/{id}   - Update contact
DELETE /api/company-contact/{id}   - Delete contact
```

#### User Administration (Admin Only)
```
GET    /api/admin/users            - List all users
POST   /api/admin/users            - Create user
PUT    /api/admin/users/{id}       - Update user
DELETE /api/admin/users/{id}       - Delete user
```

#### Reference Data
```
GET    /api/country                - List countries
POST   /api/country                - Create country
GET    /api/city                   - List cities
POST   /api/city                   - Create city
```

#### File Upload
```
POST   /api/images                 - Upload image files
```

### Authentication Flow

1. **Login Request**
   ```bash
   curl -X POST http://localhost:8080/api/authenticate \
     -H "Content-Type: application/json" \
     -d '{"username":"azad","password":"azad"}'
   ```

2. **Response**
   ```json
   {
     "id_token": "eyJhbGciOiJIUzUxMiJ9..."
   }
   ```

3. **Use Token in Subsequent Requests**
   ```bash
   curl -X GET http://localhost:8080/api/company \
     -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
   ```

## Security

### JWT Authentication

The system uses JWT (JSON Web Tokens) for stateless authentication:

- **Algorithm:** HS512 (HMAC with SHA-512)
- **Token Validity:** 24 hours (standard), 30 days (remember-me)
- **Token Format:** Bearer token in Authorization header
- **Claims:** subject, authorities, issuedAt, expiresAt

### Authorization

Two-level authorization system:

1. **Role-Based Access Control (RBAC)**
   - Roles: `ROLE_ADMIN`, `ROLE_USER`
   - Assigned to users

2. **Permission-Based Access Control**
   - Fine-grained permissions (e.g., `COMPANY_ACTIONS`, `USER_ACTIONS`)
   - Assigned to roles
   - Checked at method level with `@PreAuthorize`

### Security Headers

The application implements security best practices:

- **Content Security Policy (CSP)** - Restricts resource loading
- **X-Frame-Options** - Prevents clickjacking
- **Referrer-Policy** - Controls referrer information
- **Permissions-Policy** - Restricts browser features

### CORS Configuration

Cross-Origin Resource Sharing is configured to allow:
- All origins (configurable for production)
- Standard HTTP methods
- All headers

## Database

### Schema

The application automatically creates and updates the database schema using Hibernate DDL.

#### Main Tables

**User Management:**
- `user` - System users
- `role` - Role definitions
- `permission` - Permission definitions
- `user_role` - User-role mappings
- `role_permission` - Role-permission mappings

**Company Management:**
- `company` - Company master data
- `company_address` - Company addresses
- `company_contact` - Company contacts

**Customer Management:**
- `customer` - Customer master data
- `customer_address` - Customer addresses
- `customer_contact` - Customer contacts
- `customer_note` - Customer communications

**Product Management:**
- `product` - Product catalog
- `product_variant` - Product SKUs/variants
- `product_variant_attribute` - Variant specifications
- `product_variant_image` - Product images
- `category` - Product categories
- `product_category` - Product-category mappings
- `measurement` - Measurement definitions
- `measurement_unit` - Standard units

**Reference Data:**
- `country` - Country reference
- `city` - City reference
- `currency` - Currency definitions
- `app_settings` - System configuration

### Database Optimization

The application includes several performance optimizations:

- **HikariCP Connection Pooling** - Fast, reliable connection management
- **Batch Operations** - Batch size of 25 for insert/update operations
- **Prepared Statement Caching** - 250 statement cache
- **UTC Timezone** - Normalized time handling
- **Deferred Bootstrap** - Faster application startup

### Audit Trail

All entities include automatic audit fields:
- `created_by` - User who created the record
- `created_date` - Creation timestamp
- `last_modified_by` - User who last modified the record
- `last_modified_date` - Last modification timestamp

## Monitoring

### Spring Actuator Endpoints

Management endpoints are available at `/management`:

- `/management/health` - Application health status
- `/management/info` - Application information
- `/management/env` - Environment properties
- `/management/loggers` - Logger configuration
- `/management/configprops` - Configuration properties
- `/management/prometheus` - Prometheus metrics

**Note:** These endpoints require admin authentication in production.

## Development

### Building for Production

1. **Update production configuration** in `application-prod.yml`
2. **Build the project:**
   ```bash
   mvn clean package -Pprod
   ```
3. **Run the JAR:**
   ```bash
   java -jar target/erp-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
   ```

### Running Tests

```bash
mvn test
```

### Code Quality

The project uses:
- **MapStruct** for type-safe bean mapping
- **Spring Validation** for request validation
- **Custom validators** for complex business rules
- **Exception handlers** for consistent error responses

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contact

Project Link: [https://github.com/azadky/Spring-boot-erp-system-backend-main](https://github.com/azadky/Spring-boot-erp-system-backend-main)

## Acknowledgments

- Built with [Spring Boot](https://spring.io/projects/spring-boot)
- Powered by [JHipster](https://www.jhipster.tech/)
- Documentation with [SpringDoc OpenAPI](https://springdoc.org/)
