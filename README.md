# Spring Dependency Injection - Constructor & Setter Injection

This project demonstrates Spring Framework's Dependency Injection using both Constructor and Setter Injection with XML and Annotation-based configurations.

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/training/
│   │       ├── model/
│   │       │   └── Student.java
│   │       ├── config/
│   │       │   └── AppConfig.java
│   │       ├── XMLConfigMain.java
│   │       └── AnnotationConfigMain.java
│   └── resources/
│       └── applicationContext.xml
└── pom.xml
```

## Features

- **Student POJO**: Contains fields for studentId, name, course, and year
- **Constructor Injection**: Injects all values through constructor
- **Setter Injection**: Injects values through setter methods
- **XML Configuration**: Uses Spring XML configuration file
- **Annotation Configuration**: Uses Java-based @Configuration and @Bean annotations

## Running the Application

### XML Configuration
```bash
mvn clean compile exec:java -Dexec.mainClass="com.training.XMLConfigMain"
```

### Annotation Configuration
```bash
mvn clean compile exec:java -Dexec.mainClass="com.training.AnnotationConfigMain"
```

## Output

Both configurations will display:
- Constructor Injection: Student object created via constructor
- Setter Injection: Student object created via setter methods
