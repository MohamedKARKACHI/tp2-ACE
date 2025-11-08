# tp2-ACE

# Enterprise Dependency Injection Framework

## Version 2.1.0

A comprehensive Spring Framework-based dependency injection implementation demonstrating multiple configuration strategies and best practices for enterprise Java applications.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Technologies](#technologies)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Usage](#usage)
- [Architecture](#architecture)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

This project implements a robust dependency injection framework using Spring Framework, showcasing both XML-based and annotation-based configuration approaches. The framework demonstrates separation of concerns through layered architecture with Data Access Objects (DAO), Business Logic Layer, and Presentation Layer.

## ✨ Features

- **Multiple Configuration Strategies**: Supports both XML and annotation-based Spring configuration
- **Profile-Based Bean Activation**: Environment-specific implementations (production/development)
- **Dependency Injection**: Constructor and setter-based injection patterns
- **Layered Architecture**: Clear separation between data access, business logic, and presentation layers
- **Comprehensive Testing**: Unit tests with JUnit framework
- **Enterprise-Ready**: Follows best practices for maintainable and scalable code

## 📁 Project Structure

```
dependency-injection-framework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── dao/              # Data Access Object layer
│   │   │   │   ├── IDao.java
│   │   │   │   ├── DaoImpl.java      # Production implementation
│   │   │   │   └── DaoImpl2.java     # Development implementation
│   │   │   ├── metier/           # Business logic layer
│   │   │   │   ├── IMetier.java
│   │   │   │   └── MetierImpl.java
│   │   │   ├── presentation/      # Presentation layer
│   │   │   │   ├── Presentation2.java    # Annotation-based
│   │   │   │   └── PresentationXML.java  # XML-based
│   │   │   └── org/learn/
│   │   │       └── App.java       # Main application entry point
│   │   └── resources/
│   │       └── applicationContext.xml
│   └── test/
│       └── java/
│           ├── metier/
│           │   └── MetierImplTest.java
│           └── org/learn/
│               └── AppTest.java
├── pom.xml
└── README.md
```

## 🛠 Technologies

- **Java**: 17
- **Spring Framework**: 6.1.5
- **Maven**: Build and dependency management
- **JUnit**: 4.13.2 (Testing framework)
- **Mockito**: 5.1.1 (Mocking framework for tests)

## 📦 Prerequisites

Before running this project, ensure you have the following installed:

- **JDK**: Version 17 or higher
- **Maven**: Version 3.6.0 or higher
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code (optional but recommended)

## 🚀 Installation

1. **Extract the project files**
   ```bash
   cd dependency-injection-framework
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Verify installation**
   ```bash
   mvn test
   ```

## ⚙️ Configuration

### XML Configuration

The project includes `applicationContext.xml` for XML-based bean configuration. This file defines:
- Data Access Object beans (production and development)
- Business service bean with dependency injection
- Bean scopes and lifecycle management

### Annotation Configuration

Annotation-based configuration is demonstrated in `Presentation2.java` using:
- `@Component` and `@Repository` annotations
- `@Profile` for environment-specific beans
- `@Autowired` for dependency injection
- `@ComponentScan` for automatic bean discovery

### Profile Configuration

The framework supports two profiles:
- **production**: Uses `DaoImpl` with production data
- **development**: Uses `DaoImpl2` with mock/development data

Activate profiles using:
```java
context.getEnvironment().setActiveProfiles("development");
```

## 💻 Usage

### Running with XML Configuration

Execute the XML-based presentation:
```bash
mvn exec:java -Dexec.mainClass="presentation.PresentationXML"
```

Or run directly:
```bash
java -cp target/classes:target/dependency/* presentation.PresentationXML
```

### Running with Annotation Configuration

Execute the annotation-based presentation:
```bash
mvn exec:java -Dexec.mainClass="presentation.Presentation2"
```

### Running Main Application

Execute the main application entry point:
```bash
mvn exec:java -Dexec.mainClass="org.learn.App"
```

## 🏗 Architecture

### Layer Separation

1. **DAO Layer** (`dao` package)
   - Abstracts data access operations
   - Provides interface-based design
   - Multiple implementations for different environments

2. **Business Layer** (`metier` package)
   - Contains business logic and calculations
   - Depends on DAO layer through dependency injection
   - Implements business rules and operations

3. **Presentation Layer** (`presentation` package)
   - Handles application initialization
   - Configures Spring context
   - Demonstrates different configuration approaches

### Dependency Injection Patterns

- **Constructor Injection**: Preferred method for required dependencies
- **Setter Injection**: Alternative for optional dependencies
- **Field Injection**: Using `@Autowired` annotation (less recommended)

## 🧪 Testing

Run all tests:
```bash
mvn test
```

Run specific test class:
```bash
mvn test -Dtest=MetierImplTest
```

### Test Coverage

- Unit tests for business logic layer
- Mock implementations for isolated testing
- Integration tests for Spring context loading

## 📝 Code Examples

### Creating a DAO Implementation

```java
@Repository("myDao")
@Profile("development")
public class MyDaoImpl implements IDao {
    @Override
    public double getValue() {
        return 42.0;
    }
}
```

### Using Business Service

```java
@Autowired
private IMetier businessService;

double result = businessService.calcul();
```

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Create a feature branch for your changes
2. Implement your modifications
3. Test your changes thoroughly
4. Submit your contribution for review

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Authors

- **Development Team** - Enterprise Solutions

## 🙏 Acknowledgments

- Spring Framework community
- Maven project structure
- Java development best practices

## 📞 Support

For issues, questions, or contributions, please contact the development team.

---

**Last Updated**: 2024
**Version**: 2.1.0

