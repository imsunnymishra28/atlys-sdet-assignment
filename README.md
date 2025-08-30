# Atlys SDET Assignment (Java + Selenium + Rest Assured)

##  How to Run

### Prerequisites
- Install Java 11+
- Install Maven
- Install Chrome browser + ChromeDriver (make sure chromedriver is in PATH)

### Maven Dependencies
- Selenium Java
- TestNG
- Rest Assured
- Maven Surefire Plugin


### Run UI Tests
```bash
mvn clean test -Dtest=tests.SearchTests
```

### Run API Tests
```bash
mvn clean test -Dtest=api.SearchApiTests
```

### Run All Tests
```bash
mvn clean test
```

## Project Structure
- `pages/` → Page Object classes
- `tests/` → Selenium UI tests
- `api/` → Rest Assured API tests
