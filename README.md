# devops-java-monorepo
Java Maven Monorepo for Git and DevOps Practice

## Overview

This repository contains three small, independent Java applications in one
monorepo. Each application has its own Maven configuration, source code, and
unit tests. There is no parent Maven project or shared application dependency,
so each project can be built separately or extracted into its own repository.

- **Calculator:** adds, subtracts, multiplies, and divides numbers. Division by
  zero is rejected with a clear error.
- **Banking:** creates an account, deposits and withdraws money, and displays
  the balance. It uses `BigDecimal`, rejects negative amounts, and prevents
  withdrawals beyond the available balance. A new account starts at zero;
  zero-value transactions are allowed.
- **Student management:** adds, views, updates, deletes, and lists students by
  ID. Records are stored only in memory and disappear when the program exits.
  Duplicate IDs and operations on missing IDs are rejected.

## Repository structure

```text
devops-java-monorepo/
|-- projects/
|   |-- calculator-app/
|   |   |-- pom.xml
|   |   `-- src/
|   |       |-- main/java/com/example/calculator/
|   |       |   |-- Calculator.java
|   |       |   `-- CalculatorApp.java
|   |       `-- test/java/com/example/calculator/
|   |           `-- CalculatorTest.java
|   |-- banking-app/
|   |   |-- pom.xml
|   |   `-- src/
|   |       |-- main/java/com/example/banking/
|   |       |   |-- BankAccount.java
|   |       |   `-- BankingApp.java
|   |       `-- test/java/com/example/banking/
|   |           `-- BankAccountTest.java
|   `-- student-app/
|       |-- pom.xml
|       `-- src/
|           |-- main/java/com/example/student/
|           |   |-- Student.java
|           |   |-- StudentManager.java
|           |   `-- StudentApp.java
|           `-- test/java/com/example/student/
|               `-- StudentManagerTest.java
|-- README.md
`-- .gitignore
```

## Technologies and requirements

- Java Development Kit (JDK) 17
- Apache Maven 3.6.3 or later
- JUnit 5 for unit tests
- Git for version control

Ensure `java`, `javac`, and `mvn` are available in the VS Code PowerShell
terminal. Maven may need internet access to download its plugins and test
dependencies on the first build.

## Build and test manually

Run each application's commands **individually from the repository root**.
Return to the root before starting another application's commands; the `cd`
commands below are not intended to be run consecutively from inside a project.

### Calculator

```powershell
cd projects\calculator-app
mvn clean test
```

### Banking

```powershell
cd projects\banking-app
mvn clean test
```

### Student management

```powershell
cd projects\student-app
mvn clean test
```

For any one application, after changing into its directory, you can also run:

```powershell
mvn compile       # Compile the application
mvn test          # Compile and run unit tests
mvn package       # Run tests and create a JAR in target
```

`mvn clean test` first removes the selected application's previous `target`
directory, then compiles and runs its tests. Maven commands do not build the
other applications.

## Run the applications manually

From the repository root, choose one block. Compile the selected application
before running it; its main class prints a demonstration rather than prompting
for input. Return to the root before choosing another block.

```powershell
cd projects\calculator-app
mvn compile
java -cp target\classes com.example.calculator.CalculatorApp
```

```powershell
cd projects\banking-app
mvn compile
java -cp target\classes com.example.banking.BankingApp
```

```powershell
cd projects\student-app
mvn compile
java -cp target\classes com.example.student.StudentApp
```

## Git and DevOps learning objectives

- Practice making meaningful commits for separate applications and inspecting
  the history with `git log`.
- Compare regular and bare clones and learn how repository size affects cloning.
- Explore Maven's compile, test, and package lifecycle stages independently.
- Practice analyzing a copy of the repository and extracting a project with
  `git filter-repo`. For example, filtering by
  `projects/calculator-app/` leaves that application's `pom.xml`, sources, and
  tests at the root of the extracted repository. Perform history rewriting only
  on a separate clone after reviewing the tool's documentation.
- Later, create your own GitHub Actions workflows to explore CI/CD.
