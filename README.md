# Spring Boot Batch Application - Metadata Export System

A robust Spring Boot batch processing application designed to extract, transform, and export metadata from database systems to cloud storage (AWS S3) with XML formatting capabilities. This project demonstrates enterprise-level batch processing patterns using Spring Batch framework.

## 🚀 Features

- **Spring Batch Processing**: Efficient batch processing with chunk-based reading, processing, and writing
- **Multi-Database Support**: Compatible with MySQL, PostgreSQL, SQL Server, and H2 databases
- **Cloud Storage Integration**: Automatic upload to AWS S3 with fallback to local storage
- **XML Export**: Converts database metadata to well-formatted XML files
- **Scheduled Execution**: Configurable cron-based scheduling for automated batch jobs
- **Modular Architecture**: Separated into common library and batch application modules
- **Enterprise Utilities**: Comprehensive utility library for AWS, Azure, REST APIs, encryption, and file transfer

## 📋 Project Structure

```
Spring-Boot-Batch-application/
├── CommonsStlTechPub/          # Common utility library module
│   ├── src/main/java/com/accenture/techpubs/
│   │   ├── aspects/            # AOP logging and monitoring
│   │   ├── aws/                # AWS S3 utilities
│   │   ├── azure/              # Azure storage utilities
│   │   ├── rest/               # REST client utilities
│   │   ├── utils/              # General utilities (GPG, PGP, FTP, SFTP, etc.)
│   │   └── model/              # Common data models
│   └── pom.xml
│
└── extractImportTridionBatch1/  # Main batch application
    ├── src/main/java/com/accenture/exportmetadatabatch/
    │   ├── config/             # Spring configuration classes
    │   ├── entities/           # JPA entities
    │   ├── repositories/       # Data access repositories
    │   ├── dtos/               # Data transfer objects
    │   └── components/         # Business logic components
    ├── src/main/resources/
    │   └── application.yml     # Application configuration
    └── pom.xml
```

## 🛠️ Technology Stack

- **Framework**: Spring Boot 2.7.18
- **Batch Processing**: Spring Batch
- **Java Version**: 11
- **Build Tool**: Maven
- **Database**: MySQL / PostgreSQL / SQL Server / H2
- **Cloud Services**: AWS S3
- **Libraries**:
  - Lombok (for reducing boilerplate code)
  - JAXB (for XML marshalling)
  - Bouncy Castle (for encryption)
  - JSch (for SFTP operations)
  - Spring WebFlux (for reactive REST calls)

## 📦 Prerequisites

Before running this application, ensure you have:

- **Java 11** or higher installed
- **Maven 3.6+** installed
- **Database** (MySQL/PostgreSQL/SQL Server) set up and running
- **AWS Account** with S3 access (optional, for cloud storage)
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code) recommended

## ⚙️ Configuration

### 1. Database Configuration

Edit `extractImportTridionBatch1/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/your_database
    username: your_username
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver
  
  jpa:
    hibernate:
      ddl-auto: update
      show-sql: true
```

### 2. AWS S3 Configuration

Configure AWS credentials in `application.yml`:

```yaml
aws:
  s3:
    accessKey: ${S3_ACCESS_KEY:your_access_key}
    secretKey: ${S3_SECRET_KEY:your_secret_key}
    region: ${S3_REGION:eu-central-1}
    bucket-name: ${S3_BUCKET_NAME:your-bucket-name}
    processedFolder: "s3://your-bucket/batch/metadata/"
```

**⚠️ Security Note**: Use environment variables for sensitive credentials instead of hardcoding them.

### 3. Batch Scheduling

Configure the cron expression for batch job execution:

```yaml
spring:
  batch:
    extractImportTridion:
      schedule: ${CRON_EXP:0 */1 * * * *}  # Runs every minute (adjust as needed)
```

Common cron patterns:
- `0 0 1 * * *` - Daily at 1 AM
- `0 0 */6 * * *` - Every 6 hours
- `0 0 0 * * MON-FRI` - Weekdays at midnight

## 🏗️ Building the Project

### Step 1: Build the Common Library

First, build and install the common library module:

```bash
cd CommonsStlTechPub
mvn clean install
```

This will create a JAR file and install it to your local Maven repository.

### Step 2: Build the Batch Application

```bash
cd extractImportTridionBatch1
mvn clean package
```

The executable JAR will be created in `target/exportMetadataBatch-0.0.1.jar`

## 🚀 Running the Application

### Option 1: Using Maven

```bash
cd extractImportTridionBatch1
mvn spring-boot:run
```

### Option 2: Using the JAR file

```bash
cd extractImportTridionBatch1
java -jar target/exportMetadataBatch-0.0.1.jar
```

### Option 3: With Environment Variables

```bash
export DATABASE_URL=jdbc:mysql://localhost:3306/your_db
export DATABASE_USERNAME=your_user
export DATABASE_PASSWORD=your_pass
export S3_ACCESS_KEY=your_key
export S3_SECRET_KEY=your_secret

java -jar target/exportMetadataBatch-0.0.1.jar
```

## 📊 How It Works

### Batch Job Flow

1. **Read Phase**: 
   - Reads metadata from `met_famille` and related tables
   - Processes data in chunks of 10 records

2. **Process Phase**:
   - Transforms database records into `FamilleDto` objects
   - Handles two levels of metadata hierarchy (Famille and LCDVS)

3. **Write Phase**:
   - Converts DTOs to XML format using JAXB
   - Attempts to upload to AWS S3
   - Falls back to local storage if S3 upload fails

### Batch Steps

- **processFamilleStep**: Processes family-level metadata (Level 1)
- **processLcdvsStep**: Processes LCDVS-level metadata (Level 2)

## 🗄️ Database Schema

The application works with the following main entities:

- **met_famille**: Family metadata
- **met_lcdvs**: LCDVS metadata
- **met_famille_thesaurus**: Family thesaurus data
- **met_lcdvs_thesaurus**: LCDVS thesaurus data
- **met_languages**: Language configurations

## 🔧 Common Library Features

The `CommonsStlTechPub` module provides:

- **AWS Integration**: S3 file upload/download utilities
- **Azure Integration**: Azure Blob Storage utilities
- **REST Clients**: Synchronous and asynchronous REST API clients
- **Encryption**: GPG and PGP encryption/decryption utilities
- **File Transfer**: FTP and SFTP connectors
- **AOP Logging**: Aspect-oriented logging for method execution tracking
- **Date Utilities**: Date manipulation and formatting helpers
- **XML Utilities**: XML conversion and processing tools

## 🧪 Testing

Run tests using Maven:

```bash
mvn test
```

## 📝 Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `DATABASE_URL` | Database connection URL | `jdbc:mysql://localhost:3306/public` |
| `DATABASE_USERNAME` | Database username | `root` |
| `DATABASE_PASSWORD` | Database password | - |
| `S3_ACCESS_KEY` | AWS access key | - |
| `S3_SECRET_KEY` | AWS secret key | - |
| `S3_REGION` | AWS region | `eu-central-1` |
| `S3_BUCKET_NAME` | S3 bucket name | - |
| `CRON_EXP` | Cron expression for scheduling | `0 */1 * * * *` |

## 🔒 Security Considerations

1. **Never commit credentials**: Use environment variables or secure configuration management
2. **Encrypt sensitive data**: The application supports GPG/PGP encryption for sensitive files
3. **Use IAM roles**: For production, prefer AWS IAM roles over access keys
4. **Database security**: Ensure database connections use SSL/TLS in production

## 📈 Monitoring and Logging

The application includes:
- Spring Batch job execution tracking
- AOP-based method execution time logging
- Parameter logging for debugging
- SQL query logging (when `show-sql: true`)

## 🤝 Contributing

This is a portfolio project. For questions or suggestions, please open an issue or contact the maintainer.

## 📄 License

This project is provided as-is for portfolio and demonstration purposes.

## 👨‍💻 Author

Developed as part of a professional portfolio showcasing Spring Boot batch processing capabilities.

## 🔗 Related Technologies

- [Spring Batch Documentation](https://docs.spring.io/spring-batch/docs/current/reference/html/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [AWS SDK for Java](https://aws.amazon.com/sdk-for-java/)

---

**Note**: This application is designed for enterprise batch processing scenarios and demonstrates best practices in Spring Boot batch application development.
