# Selenium AWS SDET Project

Complete Selenium + TestNG + Maven framework for AWS CI/CD pipeline demo.

## Project Structure

```
SeleniumAWSProject/
├── src/test/java/
│   ├── base/
│   │   └── BaseTest.java           ← WebDriver setup + Extent Reports
│   ├── pages/
│   │   ├── GoogleSearchPage.java   ← Page Object: Google
│   │   ├── DemoQAFormPage.java     ← Page Object: DemoQA Form
│   │   └── WikipediaPage.java      ← Page Object: Wikipedia
│   ├── tests/
│   │   ├── GoogleSearchTest.java   ← 4 test cases (TC_001–TC_004)
│   │   ├── DemoQAFormTest.java     ← 3 test cases (TC_005–TC_007)
│   │   └── WikipediaTest.java      ← 3 test cases (TC_008–TC_010)
│   └── utils/
│       ├── ExtentReportListener.java
│       └── WaitUtils.java
├── src/test/resources/
│   └── log4j2.xml
├── test-output/                    ← Generated (ExtentReport.html here)
├── screenshots/                    ← Generated (failure screenshots)
├── pom.xml
├── testng.xml
├── Dockerfile
├── Jenkinsfile
└── README.md
```

## Tests (10 Test Cases Total)

| Test Class       | Test Cases            | Website           |
|------------------|-----------------------|-------------------|
| GoogleSearchTest | TC_001 to TC_004      | google.com        |
| DemoQAFormTest   | TC_005 to TC_007      | demoqa.com        |
| WikipediaTest    | TC_008 to TC_010      | wikipedia.org     |

## Run Locally

### Prerequisites
- Java 17
- Maven 3.9+
- Google Chrome browser installed

### Run in visible browser mode (local dev):
```bash
mvn clean test -Dheadless=false
```

### Run in headless mode (like Docker/CI):
```bash
mvn clean test -Dheadless=true
```

### View Report
After running, open:
```
test-output/ExtentReport.html
```

## Run with Docker
```bash
# Build image
docker build -t selenium-aws-tests .

# Run tests
docker run --name selenium-test selenium-aws-tests

# Copy report out
docker cp selenium-test:/app/test-output ./test-output

# View report
open test-output/ExtentReport.html
```

## Deploy to AWS
1. Push to GitHub
2. Jenkins picks up Jenkinsfile
3. Maven builds → Docker runs tests → Reports upload to S3
4. CloudWatch monitors logs

## Technologies
- Selenium 4.18.1
- TestNG 7.9.0
- ExtentReports 5.1.1
- WebDriverManager 5.7.0
- Log4j2
- Maven
- Docker
- Jenkins
- AWS (EC2, S3, IAM, CloudWatch)
