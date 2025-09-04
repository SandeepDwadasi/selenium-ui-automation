# Selenium UI Automation Framework

A comprehensive Java-based Selenium UI automation framework with Cucumber BDD, TestNG, and extensive utility features for robust web application testing.

## 🚀 Framework Features

### Core Components
- **Page Object Model (POM)** - Organized page classes with reusable methods
- **Cucumber BDD** - Behavior-driven development with Gherkin syntax
- **TestNG Integration** - Powerful test execution and reporting
- **Singleton Configuration** - Centralized configuration management
- **Object Repository** - Centralized element locator management
- **Comprehensive Utilities** - Screenshot, wait, and element interaction utilities

### Advanced Features
- **Cross-browser Testing** - Chrome, Firefox, Edge, Safari support
- **Parallel Execution** - Multi-threaded test execution
- **Headless Execution** - Support for headless browser testing
- **Screenshot on Failure** - Automatic screenshot capture for failed tests
- **Comprehensive Logging** - Log4j2 with multiple appenders
- **Extent Reports** - Rich HTML test reports
- **WebDriverManager** - Automatic driver management
- **Flexible Configuration** - Environment-specific property files

## 📁 Project Structure

```
selenium-ui-automation/
├── src/
│   ├── main/java/com/automation/
│   │   ├── base/
│   │   │   ├── DriverManager.java          # WebDriver management
│   │   │   └── BaseTest.java               # Base test class
│   │   ├── config/
│   │   │   └── ConfigManager.java          # Singleton configuration
│   │   ├── pages/
│   │   │   ├── BasePage.java               # Base page class
│   │   │   └── LoginPage.java              # Login page implementation
│   │   ├── utils/
│   │   │   ├── ScreenshotUtils.java        # Screenshot utilities
│   │   │   ├── WaitUtils.java              # Wait utilities
│   │   │   └── ElementUtils.java           # Element interaction utilities
│   │   └── objectrepository/
│   │       └── ObjectRepository.java       # Centralized locators
│   └── test/
│       ├── java/com/automation/
│       │   ├── runners/
│       │   │   └── TestRunner.java         # Cucumber test runner
│       │   └── stepdefinitions/
│       │       ├── LoginStepDefinitions.java # Login step definitions
│       │       └── Hooks.java              # Cucumber hooks
│       └── resources/
│           ├── features/
│           │   └── login.feature           # Cucumber feature files
│           ├── config/
│           │   └── application.properties  # Configuration properties
│           ├── log4j2.xml                  # Logging configuration
│           └── testng.xml                  # TestNG suite configuration
├── target/                                 # Build output directory
├── pom.xml                                 # Maven dependencies
└── README.md                               # This file
```

## 🛠️ Prerequisites

- **Java 11** or higher
- **Maven 3.6+**
- **Chrome/Firefox/Edge** browser installed
- **IDE** (IntelliJ IDEA, Eclipse, VS Code)

## ⚡ Quick Start

### 1. Navigate to Project Directory
```bash
cd "C:\Users\Latha\Documents\QA Automation\selenium-ui-automation"
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Update Configuration
Edit `src/test/resources/config/application.properties`:
```properties
app.base.url=https://your-application-url.com
browser.name=chrome
browser.headless=false
```

### 4. Run Tests

#### Run All Tests
```bash
mvn test
```

#### Run Specific Tags
```bash
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
```

#### Run with Different Browser
```bash
mvn test -Dbrowser.name=firefox
mvn test -Dbrowser.name=edge
```

#### Run in Headless Mode
```bash
mvn test -Dbrowser.headless=true
```

#### Run with TestNG
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

## 🔧 Configuration

### Browser Configuration
```properties
# Browser settings
browser.name=chrome                    # chrome, firefox, edge, safari
browser.headless=false                 # true for headless execution
browser.implicit.wait=10               # Implicit wait in seconds
browser.explicit.wait=20               # Explicit wait in seconds
browser.page.load.timeout=30           # Page load timeout in seconds
```

### Application Configuration
```properties
# Application settings
app.base.url=https://example.com       # Base URL of application
app.environment=dev                    # Environment (dev, test, prod)
```

### Test Data Configuration
```properties
# Test data paths
test.data.path=src/test/resources/testdata/
screenshot.path=target/screenshots/
report.path=target/reports/
```

## 📝 Writing Tests

### 1. Create Feature File
Create a new `.feature` file in `src/test/resources/features/`:

```gherkin
@login
Feature: User Login
  As a user
  I want to login to the application
  So that I can access my account

  @smoke
  Scenario: Successful login
    Given I am on the login page
    When I login with username "user@example.com" and password "password123"
    Then I should be redirected to the home page
```

### 2. Create Step Definitions
Create step definition class in `src/test/java/com/automation/stepdefinitions/`:

```java
@Given("I am on the login page")
public void i_am_on_the_login_page() {
    loginPage.navigateToLoginPage();
}

@When("I login with username {string} and password {string}")
public void i_login_with_credentials(String username, String password) {
    loginPage.login(username, password);
}
```

### 3. Create Page Object
Create page class in `src/main/java/com/automation/pages/`:

```java
public class LoginPage extends BasePage {
    public LoginPage navigateToLoginPage() {
        navigateToUrl(config.getBaseUrl() + "/login");
        return this;
    }
    
    public void login(String username, String password) {
        typeText(ObjectRepository.LoginPage.USERNAME_FIELD, username);
        typeText(ObjectRepository.LoginPage.PASSWORD_FIELD, password);
        clickElement(ObjectRepository.LoginPage.LOGIN_BUTTON);
    }
}
```

## 🏷️ Test Tags

Use tags to organize and run specific test groups:

- `@smoke` - Critical functionality tests
- `@regression` - Full regression test suite
- `@positive` - Positive test scenarios
- `@negative` - Negative test scenarios
- `@api` - API integration tests
- `@mobile` - Mobile responsive tests
- `@performance` - Performance tests
- `@security` - Security tests
- `@chrome` - Chrome-specific tests
- `@firefox` - Firefox-specific tests

## 📊 Reports

### Cucumber Reports
- **HTML Report**: `target/cucumber-reports/html-report/index.html`
- **JSON Report**: `target/cucumber-reports/cucumber.json`
- **XML Report**: `target/cucumber-reports/cucumber.xml`

### TestNG Reports
- **HTML Report**: `target/surefire-reports/index.html`
- **XML Report**: `target/surefire-reports/testng-results.xml`

### Extent Reports
- **Rich HTML Report**: `target/extent-reports/index.html`

### Screenshots
- **Failure Screenshots**: `target/screenshots/`
- **Custom Screenshots**: Available via `ScreenshotUtils.captureScreenshot()`

## 📋 Logs

### Log Files Location
- **All Logs**: `target/logs/automation.log`
- **Error Logs**: `target/logs/error.log`
- **Debug Logs**: `target/logs/debug.log`
- **Test Execution**: `target/logs/test-execution.log`

### Log Levels
- **DEBUG** - Detailed debugging information
- **INFO** - General information messages
- **WARN** - Warning messages
- **ERROR** - Error messages

## 🔄 CI/CD Integration

### Jenkins Pipeline Example
```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test -Dcucumber.filter.tags="@smoke"'
            }
        }
        stage('Reports') {
            steps {
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/cucumber-reports/html-report',
                    reportFiles: 'index.html',
                    reportName: 'Cucumber Report'
                ])
            }
        }
    }
}
```

### GitHub Actions Example
```yaml
name: UI Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 11
        uses: actions/setup-java@v2
        with:
          java-version: '11'
          distribution: 'adopt'
      - name: Run tests
        run: mvn clean test -Dbrowser.headless=true
```

## 🛡️ Best Practices

### Page Object Model
- Keep page methods focused and atomic
- Use meaningful method names
- Return page objects for method chaining
- Implement page verification methods

### Test Data Management
- Use external data sources (JSON, Excel, CSV)
- Implement data providers for parameterized tests
- Keep test data separate from test logic
- Use environment-specific test data

### Error Handling
- Implement proper exception handling
- Use custom exceptions for specific scenarios
- Log errors with appropriate context
- Provide meaningful error messages

### Maintenance
- Regular dependency updates
- Code review for new additions
- Consistent coding standards
- Documentation updates

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the automation team
- Check the documentation wiki

## 🔗 Useful Links

- [Selenium Documentation](https://selenium.dev/documentation/)
- [Cucumber Documentation](https://cucumber.io/docs/)
- [TestNG Documentation](https://testng.org/doc/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager)

---

**Happy Testing! 🚀**

## 📍 Project Location

This project is located at: `C:\Users\Latha\Documents\QA Automation\selenium-ui-automation`
