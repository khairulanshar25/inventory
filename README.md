# 📦 Inventory Management System

A modern, robust inventory management system built with Spring Boot 3, providing comprehensive product management capabilities with caching, database migrations, and RESTful APIs.

## 🚀 Features

- **Product Management**: Complete CRUD operations for inventory items
- **Advanced Search**: Search products by name, description, and status
- **Caching Support**: Redis integration available for optimal performance
- **Database Migrations**: Flyway integration for database versioning
- **API Documentation**: Interactive Swagger UI for API exploration
- **Validation**: Comprehensive input validation with custom error handling
- **Query Optimization**: Hibernate query timeout configuration (20 seconds)
- **Jetty Server**: Lightweight embedded server for better performance
- **Profile-based Configuration**: Separate configurations for different environments

## 🛠️ Tech Stack

- **Framework**: Spring Boot 3.3.4
- **Java Version**: 17 LTS
- **Database**: PostgreSQL
- **Caching**: Redis (optional, configurable)
- **Server**: Jetty (instead of Tomcat)
- **Migration**: Flyway
- **Documentation**: OpenAPI 3 (Swagger)
- **Build Tool**: Maven
- **Code Generation**: Lombok

## 📋 Prerequisites

Before running this application, make sure you have:

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+ running on localhost:5432
- Redis server (optional, for caching features)
- Git

## 🚀 Quick Start

### 1. Clone the repository
```bash
git clone <repository-url>
cd inventory-management-starter
```

### 2. Database Setup
Create a PostgreSQL database:
```sql
CREATE DATABASE inventory_db;
CREATE USER postgres WITH ENCRYPTED PASSWORD 'postgres';
GRANT ALL PRIVILEGES ON DATABASE inventory_db TO postgres;
```

### 3. Redis Setup (Optional)
If you want to enable caching features, start Redis server:
```bash
# macOS with Homebrew
brew services start redis

# Or manually
redis-server
```

### 4. Build and Run
```bash
# Build the project
mvn clean install

# Run with default profile
mvn spring-boot:run

# Run with development profile (recommended)
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

The application will start on `http://localhost:8080`

## 🚀 Production Deployment

### Running JAR File with Production Settings

After building the application, you can run the JAR file with production-optimized settings:

```bash
# Build the JAR file
mvn clean package

# Create heap dump directory (if it doesn't exist)
mkdir -p /Users/khairulanshar/java/dump

# Run with production profile and JVM optimizations
java -jar target/inventory-management-1.0.0.jar \
        -Dspring.profiles.active=prod \
        -XX:+HeapDumpOnOutOfMemoryError \
        -XX:HeapDumpPath=/Users/khairulanshar/java/dump/heapdump-`date +%s`.hprof \
        -Xms512m \
        -Xmx1024m
```

### JVM Options Explained

- **`-Dspring.profiles.active=prod`**: Activates production profile
- **`-XX:+HeapDumpOnOutOfMemoryError`**: Creates heap dump on OOM errors
- **`-XX:HeapDumpPath=...`**: Specifies location for heap dump files with timestamp
- **`-Xms512m`**: Initial heap size of 512MB
- **`-Xmx1024m`**: Maximum heap size of 1GB

### Prerequisites for Production

Before running in production, ensure you have:

1. **Production Configuration**: Create `application-prod.yml` with:
   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://your-prod-db:5432/inventory_db
       username: ${DB_USERNAME}
       password: ${DB_PASSWORD}
     jpa:
       show-sql: false
   logging:
     level:
       com.example.inventory: INFO
   ```

2. **Environment Variables**: Set database credentials securely
3. **Heap Dump Directory**: Ensure the dump path exists and has write permissions
4. **Monitoring**: Consider adding Spring Boot Actuator for health checks

## 📚 API Documentation

Once the application is running, access the interactive API documentation:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

## 🗄️ Database Schema

The application uses Flyway for database migrations with two main migration files:

### Migration Files
- `V1_0_0__schema_init.sql` - Creates the initial database schema
- `V2_0_0__data_init.sql` - Populates the database with 100+ sample products

### Products Table
- `id` (BIGINT, Primary Key, Auto-increment)
- `name` (VARCHAR(255), NOT NULL, UNIQUE)
- `description` (VARCHAR(1000))
- `quantity` (INTEGER, NOT NULL, >= 0)
- `status` (ENUM: ACTIVE, INACTIVE, DISCONTINUED, OUT_OF_STOCK)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

### Sample Data
The V2_0_0__data_init.sql migration includes 100+ sample products across various categories:
- Electronics, Home & Kitchen, Clothing & Fashion
- Books & Media, Sports & Fitness, Health & Beauty
- Office & Stationery, Automotive, Garden & Outdoor
- Toys & Games, Pet Supplies

### Running Migrations
Migrations run automatically on application startup, or manually via:
```bash
mvn flyway:migrate
```

## 🔧 Configuration

### Environment Profiles

The application supports multiple profiles for different environments:

#### Default Profile (`application.yml`)
- Basic JPA/Hibernate configuration
- Swagger/OpenAPI documentation
- Query timeout settings (20 seconds)
- Server configuration

#### Development Profile (`application-dev.yml`)
- PostgreSQL database configuration
- Flyway migration settings
- Development-specific settings

#### Production Profile (Future)
Configure `application-prod.yml` for production settings including:
- Production database settings
- Redis caching configuration
- Security settings
- Logging configuration

### Key Configuration Options

```yaml
# Query Timeout (application.yml)
hibernate:
  '[jakarta.persistence.query.timeout]': 20000
  '[hibernate.query.timeout]': 20000
  '[hibernate.connection.timeout]': 20000

# Database (application-dev.yml)
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/inventory_db
    username: postgres
    password: postgres

# Server
server:
  port: 8080
```

## 🔍 API Endpoints

### Product Management
- `GET /api/products` - List all products (with pagination)
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update existing product
- `DELETE /api/products/{id}` - Delete product
- `GET /api/products/search?name={name}` - Search products

### Example Request/Response

#### Create Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "MacBook Pro M3",
    "description": "Latest Apple laptop with M3 chip",
    "quantity": 10,
    "status": "ACTIVE"
  }'
```

#### Response
```json
{
  "id": 1,
  "name": "MacBook Pro M3",
  "description": "Latest Apple laptop with M3 chip",
  "quantity": 10,
  "status": "ACTIVE",
  "createdAt": "2025-08-27 10:30:45",
  "updatedAt": "2025-08-27 10:30:45"
}
```

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/example/inventory/
│   │   ├── config/           # Configuration classes
│   │   ├── controller/       # REST controllers
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── entity/          # JPA entities
│   │   ├── exception/       # Custom exceptions
│   │   ├── repository/      # Data repositories
│   │   └── service/         # Business logic
│   └── resources/
│       ├── application.yml      # Main configuration
│       ├── application-dev.yml  # Development profile
│       ├── lombok.config        # Lombok configuration
│       └── db/migration/        # Flyway SQL migrations
│           ├── V1_0_0__schema_init.sql
│           └── V2_0_0__data_init.sql
└── test/                    # Unit and integration tests
```

## 🧪 Testing

Run the test suite:
```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report
```

## 🐳 Docker Support (Optional)

### Docker Compose for Dependencies
```yaml
version: '3.8'
services:
  postgres:
    image: postgres:15
    environment:
      POSTGRES_DB: inventory_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"
  
  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"
```

Start dependencies:
```bash
docker-compose up -d
```

## 🔧 Development Tools

### Lombok Configuration
The project includes `lombok.config` for consistent code generation:
- Automatic getter/setter generation
- Constructor generation
- Logging field generation

### IDE Setup
- **IntelliJ IDEA**: Install Lombok plugin
- **VS Code**: Install "Lombok Annotations Support" extension
- **Eclipse**: Install Lombok agent

## 🚀 Performance Features

- **Query Optimization**: 20-second timeout prevents long-running queries
- **Jetty Server**: Lightweight, high-performance embedded server
- **Connection Pooling**: Optimized database connection management
- **Profile-based Configuration**: Environment-specific optimizations
- **Caching Ready**: Redis integration available for production use

## 🔒 Security Considerations

- Input validation on all endpoints
- SQL injection prevention through JPA/Hibernate
- Custom exception handling for better error responses
- No sensitive data logged

## 📊 Monitoring & Logging

- **SQL Logging**: Enabled in development for debugging
- **Request/Response Logging**: Structured logging for API calls
- **Health Checks**: Spring Boot Actuator endpoints (can be added)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Ensure PostgreSQL is running
   - Check connection parameters in `application-dev.yml`
   - Verify database `inventory_db` exists

2. **Migration Errors**
   - Check Flyway configuration in `application-dev.yml`
   - Ensure database user has proper permissions
   - Verify migration files in `src/main/resources/db/migration/`

3. **Profile Configuration**
   - Use `-Dspring-boot.run.profiles=dev` for development
   - Check that `application-dev.yml` exists
   - Verify profile-specific properties

4. **Lombok Not Working**
   - Install IDE plugin
   - Enable annotation processing
   - Check `lombok.config` file
   - Restart IDE

5. **Port Already in Use**
   - Change port in `application.yml`: `server.port: 8081`
   - Or kill process using port 8080

6. **Redis Connection Error (if using caching)**
   - Ensure Redis server is running
   - Check Redis configuration in profile-specific files

### Getting Help

- Check the [API Documentation](http://localhost:8080/swagger-ui.html)
- Review application logs
- Open an issue in the repository

## 📞 Contact

- **Author**: Support Team
- **Email**: halo@khairulanshar.com
- **Project**: Inventory Management System v1.0.0

---

Built with ❤️ using Spring Boot 3 and modern Java practices.