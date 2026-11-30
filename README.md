[![Build_Status](https://img.shields.io/github/actions/workflow/status/RomanSpichak/practical-2/main.yml?label=BUILD_STATUS&logo=githubactions&logoColor=white&style=for-the-badge)](https://github.com/RomanSpichak/practical-2/actions/workflows/main.yml)

# 🚀 Practical-2

> Java application with Maven build automation and CI/CD integration.

[![Java 25+](https://img.shields.io/badge/Java-25%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Amazon AWS](https://img.shields.io/badge/Amazon_AWS-Cloud-232F3E?style=for-the-badge&logo=amazonaws&logoColor=white)](https://aws.amazon.com/)
[![Git](https://img.shields.io/badge/Git-Version_Control-F05032?style=for-the-badge&logo=git&logoColor=white)](https://git-scm.com/)
[![Command Line](https://img.shields.io/badge/Command_Line-Terminal-000000?style=for-the-badge&logo=gnometerminal&logoColor=white)](https://en.wikipedia.org/wiki/Command-line_interface)
[![CI/CD](https://img.shields.io/badge/CI%2FCD-Automation-2088FF?style=for-the-badge&logo=githubactions&logoColor=white)](https://github.com/features/actions)
[![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-Java_IDE-000000?style=for-the-badge&logo=intellijidea&logoColor=white)](https://www.jetbrains.com/idea/)
[![SonarQube](https://img.shields.io/badge/SonarQube-Code_Quality-4E9BCD?style=for-the-badge&logo=sonarqube&logoColor=white)](https://www.sonarsource.com/products/sonarqube/)
[![Build Status](https://img.shields.io/github/actions/workflow/status/RomanSpichak/practical-2/main.yml?label=Build&logo=githubactions&logoColor=white&style=for-the-badge)](https://github.com/RomanSpichak/practical-2/actions/workflows/main.yml)

## 📖 Description

**Practical-2** is a Java learning project developed using Maven.

The project demonstrates application development with Java 25+, dependency management and build automation with Maven, version control with Git, and CI/CD practices. Amazon AWS is used as part of the cloud infrastructure, while IntelliJ IDEA, the command line, and SonarQube support development, execution, and code-quality analysis.

## 🧰 Tools and Technologies

| Tool / Technology | Purpose |
|---|---|
| ☕ Java 25+ | Application programming language |
| 📦 Maven | Dependency management and project builds |
| ☁️ Amazon AWS | Cloud infrastructure |
| 🐙 Git | Source code version control |
| 💻 Command Line / Terminal | Running commands and Java applications |
| 🔄 CI/CD | Build and deployment automation |
| 🧠 IntelliJ IDEA | Java development environment |
| 🔍 SonarQube | Static code analysis and code quality |
| 🤖 GitHub Actions | Continuous integration |

## 🗺️ Diagrams

### Technology Overview

```mermaid
flowchart TB
    PROJECT["🚀 Practical-2"]

    JAVA["☕ Java 25+"]
    MAVEN["📦 Maven"]
    GIT["🐙 Git"]
    TERMINAL["💻 Command Line"]
    IDEA["🧠 IntelliJ IDEA"]
    CICD["🔄 CI/CD"]
    SONAR["🔍 SonarQube"]
    AWS["☁️ Amazon AWS"]

    PROJECT --> JAVA
    PROJECT --> MAVEN
    PROJECT --> GIT
    PROJECT --> TERMINAL
    PROJECT --> IDEA
    PROJECT --> CICD
    PROJECT --> SONAR
    PROJECT --> AWS

    JAVA --> MAVEN
    GIT --> CICD
    MAVEN --> CICD
    CICD --> SONAR
    CICD --> AWS
    TERMINAL --> MAVEN
    IDEA --> GIT

    style PROJECT fill:#6D28D9,stroke:#4C1D95,stroke-width:3px,color:#FFFFFF,font-size:24px
    style JAVA fill:#F97316,stroke:#C2410C,stroke-width:2px,color:#FFFFFF,font-size:20px
    style MAVEN fill:#DC2626,stroke:#991B1B,stroke-width:2px,color:#FFFFFF,font-size:20px
    style GIT fill:#EA580C,stroke:#C2410C,stroke-width:2px,color:#FFFFFF,font-size:20px
    style TERMINAL fill:#334155,stroke:#1E293B,stroke-width:2px,color:#FFFFFF,font-size:20px
    style IDEA fill:#111827,stroke:#000000,stroke-width:2px,color:#FFFFFF,font-size:20px
    style CICD fill:#2563EB,stroke:#1D4ED8,stroke-width:2px,color:#FFFFFF,font-size:20px
    style SONAR fill:#0891B2,stroke:#0E7490,stroke-width:2px,color:#FFFFFF,font-size:20px
    style AWS fill:#EAB308,stroke:#A16207,stroke-width:2px,color:#111827,font-size:20px
```

### Build and CI/CD Pipeline

```mermaid
flowchart LR
    CLONE["🐙 Git Clone"] --> SOURCE["📝 Java Source"]
    SOURCE --> IDEA["🧠 IntelliJ IDEA"]
    IDEA --> COMMIT["📤 Git Commit"]
    COMMIT --> CICD["🔄 CI/CD"]

    CICD --> BUILD["📦 Maven Build"]
    BUILD --> TEST["🧪 Tests"]
    TEST --> PACKAGE["📦 Package JAR"]
    PACKAGE --> SONAR["🔍 SonarQube Analysis"]
    SONAR --> DEPLOY["☁️ Amazon AWS"]

    style CLONE fill:#EA580C,stroke:#C2410C,stroke-width:2px,color:#FFFFFF,font-size:20px
    style SOURCE fill:#7C3AED,stroke:#5B21B6,stroke-width:2px,color:#FFFFFF,font-size:20px
    style IDEA fill:#111827,stroke:#000000,stroke-width:2px,color:#FFFFFF,font-size:20px
    style COMMIT fill:#F97316,stroke:#C2410C,stroke-width:2px,color:#FFFFFF,font-size:20px
    style CICD fill:#2563EB,stroke:#1D4ED8,stroke-width:2px,color:#FFFFFF,font-size:20px
    style BUILD fill:#DC2626,stroke:#991B1B,stroke-width:2px,color:#FFFFFF,font-size:20px
    style TEST fill:#9333EA,stroke:#7E22CE,stroke-width:2px,color:#FFFFFF,font-size:20px
    style PACKAGE fill:#16A34A,stroke:#166534,stroke-width:2px,color:#FFFFFF,font-size:20px
    style SONAR fill:#0891B2,stroke:#0E7490,stroke-width:2px,color:#FFFFFF,font-size:20px
    style DEPLOY fill:#EAB308,stroke:#A16207,stroke-width:2px,color:#111827,font-size:20px
```

## 📥 Clone the Repository

### Prerequisites

- Git
- Java 25 or later
- Apache Maven

Clone the project:

```bash
git clone https://github.com/RomanSpichak/practical-2.git
cd practical-2
```

## 🔨 Build the Project

Build the project and create an executable JAR package:

```bash
mvn -B clean package
```

Maven will generate build artifacts in the `target/` directory.

## ▶️ Run the Built Project

Run the application:

```bash
java -jar target/practical-2.jar
```

> Replace `practical-2.jar` with the actual JAR name from the `target/` directory if it differs.

## 📁 Project Structure

```text
practical-2/
├── src/
│   ├── main/
│   │   ├── java/       # Java source code
│   │   └── resources/  # Application resources
│   └── test/
│       └── java/       # Automated tests
├── target/             # Maven build artifacts
├── pom.xml             # Maven configuration
├── .github/
│   └── workflows/      # GitHub Actions workflows
└── README.md           # Project documentation
```

## 👤 Author

**RomanSpichak**

- 🐙 **GitHub:** [@RomanSpichak](https://github.com/RomanSpichak)
- 📦 **Repository:** [RomanSpichak/practical-2](https://github.com/RomanSpichak/practical-2)
- 🎓 **IT School:** [programming.org.ua](https://programming.org.ua/ru)

## 📄 License

No license has been specified.