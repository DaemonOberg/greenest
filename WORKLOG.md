# Greenest - Worklog

## 2026-12-22

### Issue #1 - Initialize Maven project

#### Completed

- Created the Greenest Java project in IntelliJ IDEA.
- Configured JDK 27.
- Created and configured the `pom.xml` file.
- Imported the Maven project and successfully ran Maven validation.
- Created the standard Maven project structure.
- Created the `io.github.daemonoberg.greenest` package.
- Created and successfully executed the `Main.java` class.
- Configured `.gitignore` to exclude generated files and local IDE settings.
- Created `WORKLOG.md` to document the development process.

#### What I learned

- I learned what Maven is, what the `pom.xml` file is used for, and how they are connected.
- The `pom.xml` file defines the project's configuration, dependencies, and build settings. Maven reads and follows these instructions when building the project.
- I also learned that Maven uses a standard project structure, where `src/main/java` contains the application's Java code, `src/main/resources` contains application resources, `src/test/java` contains test code, and `src/test/resources` contains resources used by tests.

#### Challenges

- Configuring Maven manually in IntelliJ IDEA.
- Understanding XML and the contents of the `pom.xml` file.
- Locating the Maven tool window in IntelliJ IDEA.
- Placing the `.gitignore` file in the correct project directory.

#### Solutions

- Manually created and configured the `pom.xml` file and imported the project into Maven.
- Learned how XML elements define the project's configuration and build settings.
- Located the Maven tool window in IntelliJ IDEA and successfully ran Maven validation.
- Moved the `.gitignore` file to the project's root directory and used `git status` to verify that unwanted files were ignored.

#### Next steps

- Finalize the initial project setup and worklog.
- Create the initial Git commit.
- Push the project to the GitHub repository.
- Complete Issue #1 – Initialize Maven project.
- Start Issue #2 – Design plant class structure.
- Plan the object-oriented structure of the application, including classes, inheritance, interfaces, and polymorphism.


## 2026-12-24

### Issue #2 - Design plant class structure

#### Completed

- Identified 11 classes, one interface and one enum.
- Identified common plant attributes.
- Designed inheritance between plant classes.
- Planned interfaces and polymorphism.
- Defined class responsibilities.
- Planned the application architecture.
- Created DESIGN.md with a Mermaid class diagram.
- Reviewed the object-oriented design.
- Completed all seven acceptance criteria.

#### What I learned

- How to represent classes, attributes and methods in UML.
- How inheritance and interface realization are represented.
- How abstract classes and interfaces work together.
- How encapsulation reduces direct access to attributes.
- How polymorphism allows different plant types to provide their own behavior.
- How separating responsibilities makes an application easier to maintain and extend.
- How to create class diagrams using Mermaid.

#### Challenges

- Understanding the differences between inheritance and interface realization.
- Understanding UML visibility modifiers.
- Understanding constructor responsibilities in subclasses.
- Separating business logic from database operations.

#### Solutions

- Used practical examples and repetitions to understand object-oriented concepts.
- Planned shared attributes and methods in an abstract Plant class.
- Defined LiquidRequirement as a common interface.
- Separated presentation, business logic and data access.
- Documented the planned architecture and class relationships in DESIGN.md.

#### Next steps

- Implement the abstract Plant class.
- Declare common plant attributes.
- Implement constructors, getters and setters.
- Verify encapsulation and object initialization.

## 2026-12-27

### Issue #3 - Implement base plant class

#### Completed

- Created the `feature/plant-model` feature branch.
- Implemented the abstract `Plant` class.
- Defined private attributes for ID, name and height.
- Implemented two protected constructors using constructor overloading.
- Implemented public getters and setters.
- Verified constructors, getters and setters through manual testing.
- Reviewed the implementation against the UML class diagram.
- Removed temporary test code and formatted the Java files.
- Successfully compiled the project using Maven.

#### What I learned

- How abstract classes provide a common foundation for subclasses.
- How encapsulation protects attributes from direct access.
- How constructor overloading supports different initialization scenarios.
- How the `this` keyword distinguishes instance fields from parameters.
- How getters retrieve values and setters modify existing values.
- How to perform a clean compilation using Maven.

#### Challenges

- Understanding constructor syntax and parameter assignment.
- Understanding how to test an abstract class.
- Understanding how to call setters on an existing object.
- Configuring Maven for command-line usage.

#### Solutions

- Practiced constructor syntax and the use of `this`.
- Used temporary anonymous subclasses to test the abstract class.
- Verified attribute values before and after calling setters.
- Configured `MAVEN_HOME` and added Maven to the system's user PATH.

#### Next steps

- Implement the Palm, Cactus and CarnivorousPlant subclasses.
- Practice inheritance using `extends` and `super`.
- Continue development on the `feature/plant-model` branch.

## 2026-12-28

### Issue #4 - Implement plant subclasses

#### Completed
- Synchronized the project with the desktop development environment.
- Configured Maven command-line access on the desktop.
- Implemented the Palm, Cactus and CarnivorousPlant subclasses.
- Applied inheritance using the abstract Plant superclass.
- Implemented overloaded constructors using super().
- Added a short comment explaining inheritance.
- Verified object initialization and inherited getter methods.
- Tested the Palm constructor with an explicit ID.
- Successfully verified all 15 expected values through manual testing.
- Removed temporary test code.
- Improved code formatting and readability.
- Reviewed IntelliJ warnings and verified the implementation against DESIGN.md.
- Successfully completed a clean Maven compilation and verified application startup.
- Completed all eight acceptance criteria.

#### What I learned
- Inheritance using the extends keyword.
- Calling superclass constructors using super().
- Constructor overloading in subclasses.
- Reusing inherited methods without duplicating code.
- Creating objects from concrete subclasses.
- Verifying object initialization through manual testing.

#### Challenges
- Understanding the relationship between superclass and subclass constructors.
- Understanding how inherited attributes are initialized.
- Understanding how to instantiate objects using overloaded constructors.
- Configuring Maven command-line access on the desktop.

#### Solutions
- Practiced constructor syntax and super() calls.
- Created temporary plant objects to verify inherited methods.
- Tested constructors with and without an explicit ID.
- Configured MAVEN_HOME and the user PATH.
- Verified the implementation through compilation and manual testing.

#### Next steps
- Implement the LiquidRequirement interface.
- Apply polymorphism to the plant model.
- Continue development on the feature/plant-model branch.

## 2026-12-29

### Issue #5 - Implement interface, enum and polymorphism

#### Completed

- Created the LiquidType enum with TAP_WATER, MINERAL_WATER and PROTEIN_DRINK.
- Created the LiquidRequirement interface.
- Defined common methods for calculating daily liquid requirements and retrieving liquid types.
- Implemented the LiquidRequirement interface in the abstract Plant class.
- Implemented the required methods in Palm, Cactus and CarnivorousPlant using @Override.
- Implemented plant-specific liquid types using the enum.
- Added temporary UnsupportedOperationException implementations for the calculation methods in preparation for TDD.
- Demonstrated polymorphism using Plant as a common reference type.
- Verified the correct liquid type for all four original plants.
- Added explanatory comments for interfaces and polymorphism.
- Verified successful compilation of all seven Java source files using Maven.
- Verified successful program execution with exit code 0.
- Reviewed the implementation against DESIGN.md.
- Reviewed all seven changed Java files using Git.
- Corrected the missing final newline in LiquidRequirement.java.
- Verified and checked off all 11 acceptance criteria.

#### What I learned

- How enums represent a fixed set of predefined values.
- How interfaces define a common contract between classes.
- How abstract classes can implement interfaces without implementing every required method.
- How concrete subclasses provide implementations of interface methods.
- How @Override helps verify method implementations.
- How polymorphism allows different object types to share a common reference type.
- How Java selects overridden methods based on the actual object type.
- How git diff HEAD displays staged and unstaged changes compared to the latest commit.

#### Challenges

- Understanding the relationship between interfaces, abstract classes and concrete subclasses.
- Understanding the difference between a reference type and an actual object type.
- Understanding how Java selects the correct overridden method.
- Implementing the interface without completing the calculation logic before TDD.

#### Solutions

- Practiced interface and polymorphism concepts through knowledge checks and repetition.
- Implemented a common interface through the abstract Plant class.
- Created four plant objects using Plant as their common reference type.
- Called getLiquidType() on each plant object and verified the returned values.
- Used temporary UnsupportedOperationException implementations to avoid incorrect calculation results.
- Verified the implementation through Maven compilation, manual testing and Git review.

#### Next steps

- Implement named constants for plant-specific liquid calculations.
- Ensure consistent measurement units in liters and meters.
- Verify constant values against the assignment specifications.
- Prepare the calculation methods for test-driven development.
- Continue development on the feature/plant-model branch.

### Issue #6 - Implement calculation constants

#### Completed
- Defined named constants for Palm, CarnivorousPlant and Cactus.
- Used private static final double for all calculation constants.
- Applied descriptive constant names using UPPER_SNAKE_CASE.
- Separated the base liquid requirement from the height-dependent requirement in CarnivorousPlant.
- Verified consistent measurement units in liters and meters.
- Verified all four constant values against the assignment specifications.
- Improved formatting consistency across the plant subclasses.
- Verified successful compilation using `mvn clean compile`.
- Reviewed source code changes using `git diff HEAD`.
- Verified all eight acceptance criteria.

#### What I learned
- How to declare and use named constants in Java.
- The purpose of private, static and final.
- The difference between class-level and instance-level fields.
- Java naming conventions for constants.
- How named constants improve readability and maintainability.
- The importance of consistent measurement units.
- How to convert centimeters to meters.

#### Challenges
- Understanding the difference between static and final.
- Choosing descriptive constant names.
- Separating fixed and height-dependent calculation values.
- Distinguishing plant height from daily liquid requirements.

#### Solutions
- Practiced constant declarations and access modifiers.
- Used separate constants for individual calculation values.
- Reviewed measurement units and naming conventions.
- Compared constant values with the assignment specifications.
- Verified compilation and reviewed the implementation.

#### Next steps
- Configure JUnit 5 using Maven.
- Create automated unit tests.
- Apply test-driven development using RED, GREEN and REFACTOR.
- Implement the first plant-specific liquid requirement calculation using named constants.
- Continue development on the feature/plant-model branch.

### Issue #7 - Configure JUnit and implement TDD

#### Completed
- Configured JUnit 5 (5.13.4) and Maven Surefire (3.5.4).
- Configured the Maven test directory.
- Created the PalmTest class with three independent unit tests.
- Tested daily liquid requirements, height modification and proportional calculations.
- Implemented the first plant-specific calculation using TDD.
- Used the inherited height getter and a named constant.
- Improved test method names, variable names and code formatting.
- Verified all three unit tests using IntelliJ and Maven.

#### Test-Driven Development

**RED**
- Created three unit tests before implementing the palm calculation.
- Executed the tests using `mvn test`.
- Verified that all three tests produced an UnsupportedOperationException because the calculation was not implemented.
- Recorded the RED phase in commit `74bfb70`.

**GREEN**
- Implemented the palm calculation using `getHeight()` and `LITERS_PER_METER`.
- Executed the same three unit tests without modifying their expected results.
- Verified that all three tests passed.
- Recorded the GREEN phase in commit `6e41d70`.

**REFACTOR**
- Reviewed the production code and retained the existing calculation because it was already simple and readable.
- Improved the first test method name.
- Renamed local variables to improve readability.
- Added blank lines between test methods and logical test phases.
- Preserved the existing test logic and expected results.
- Verified that all three tests continued to pass using IntelliJ and Maven.

#### Test Results

| Phase | Tests | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| RED | 3 | 0 | 0 | 3 | 0 |
| GREEN | 3 | 3 | 0 | 0 | 0 |
| REFACTOR | 3 | 3 | 0 | 0 | 0 |

#### What I learned and reinforced
- Applied my existing knowledge of Test-Driven Development in the Greenest project.
- Reinforced my understanding of the RED, GREEN and REFACTOR development cycle.
- Practiced configuring and executing JUnit 5 tests using Maven.
- Reinforced the Arrange, Act and Assert testing pattern.
- Improved my ability to write independent tests for different calculation scenarios.
- Practiced verifying behavior after modifying an object's state.
- Reinforced Java naming conventions and refactoring practices.
- Practiced documenting the TDD process through separate Git commits.

#### Challenges
- Understanding the difference between expected and actual test results.
- Understanding how getters and setters affect an object's state.
- Creating independent tests for different calculation scenarios.
- Maintaining consistent Java naming conventions.

#### Solutions
- Reviewed calculation formulas and expected results before writing assertions.
- Used separate Palm objects for each test.
- Applied descriptive method and variable names.
- Used automated tests to verify behavior before and after refactoring.

#### Next steps
- Complete the remaining plant-specific calculation methods.
- Create automated unit tests for Cactus and CarnivorousPlant.
- Verify the expected liquid requirements for all four original plants.
- Continue development on the feature/plant-model branch.

## 2026-12-30

### Issue #8 - Complete liquid requirement calculations

#### Completed

- Verified the existing palm calculation.
- Implemented the cactus liquid requirement calculation.
- Implemented the carnivorous plant liquid requirement calculation.
- Used named constants for all plant-specific calculations.
- Created CactusTest and CarnivorousPlantTest.
- Verified that all five JUnit tests pass using Maven.
- Updated Main to display plant names, daily liquid requirements and liquid types.
- Verified the expected results for all four original plants.
- Verified polymorphism and extensibility.
- Updated DESIGN.md with calculation verification results.

#### What I learned

- How to implement different calculations through polymorphism.
- How to use named constants in plant-specific calculations.
- How to verify calculation results using JUnit.
- How to extend the plant model without modifying existing calculation methods.

#### Challenges

- Distinguishing between plant height and daily liquid requirements.
- Using the correct constants and arithmetic operators.
- Maintaining consistent measurement units.

#### Solutions

- Used a fixed daily requirement for Cactus.
- Combined the fixed base requirement with the height-dependent requirement for CarnivorousPlant.
- Verified calculation results through automated tests and program execution.
- Used meters for plant height and liters per day for liquid requirements.

#### Next steps

- Complete and merge the plant model feature branch.
- Configure the PostgreSQL database.
- Prepare the database structure for plant storage.

### Issue #9 - Configure PostgreSQL database

#### Completed

- Installed and configured PostgreSQL Server.
- Installed and configured pgAdmin 4.
- Created a dedicated database user named greenest_user.
- Created the greenest database.
- Verified the local database connection using the dedicated database user.
- Created the plants table with four columns: id, name, plant_type and height.
- Configured an automatically generated identity column as the primary key.
- Selected appropriate PostgreSQL data types.
- Implemented NOT NULL and CHECK constraints.
- Verified that zero and negative plant heights are rejected.
- Verified successful insertion, retrieval and deletion of plant records.
- Removed temporary test records.
- Inserted and verified all four original plants.
- Created the database directory and reusable schema.sql script.
- Updated DESIGN.md with database configuration, schema and design decisions.

#### What I Learned and Reinforced

- Applied my existing knowledge of PostgreSQL and relational databases to the Greenest project.
- Refreshed my knowledge of PostgreSQL configuration and pgAdmin 4.
- Reinforced my understanding of primary keys, identity columns and database constraints.
- Practiced SQL operations using INSERT, SELECT, DELETE and RETURNING.
- Reviewed how identity sequences behave after failed insertions and deleted records.
- Reinforced my understanding of database users and permissions.
- Applied reusable SQL scripts to support database setup across development environments.

#### Challenges

- Reconfiguring the PostgreSQL development environment.
- Reviewing the available configuration options in pgAdmin 4.
- Ensuring that the database structure matched the Greenest project requirements.

#### Solutions

- Applied previous experience with PostgreSQL and relational databases.
- Reviewed database configuration and constraint settings.
- Verified database functionality through practical SQL operations.
- Tested automatic ID generation and height validation.
- Documented the database structure in database/schema.sql.

#### Next Steps

- Configure the PostgreSQL JDBC dependency in Maven.
- Implement the DatabaseConnection class.
- Configure database credentials using environment variables.
- Verify database connectivity from Java.
- Implement controlled SQL exception handling.
- Continue development on the feature/database branch.

### Issue #10 - Implement database connection

#### Completed

- Synchronized the project with the laptop development environment.
- Installed and configured PostgreSQL and pgAdmin 4 on the laptop.
- Verified that schema.sql could recreate the plants table.
- Inserted and verified all four original plants in the local database.
- Added the PostgreSQL JDBC dependency (42.7.15) to pom.xml.
- Verified the dependency using `mvn dependency:tree`.
- Configured GREENEST_DB_USER and GREENEST_DB_PASSWORD as environment variables.
- Verified that Java could access the environment variables without exposing the password.
- Implemented the DatabaseConnection class.
- Centralized the JDBC connection URL and credential retrieval.
- Implemented the getConnection() instance method using DriverManager.
- Used try-with-resources to automatically close database connections.
- Implemented controlled SQLException handling.
- Implemented connection validation using Connection.isValid(2).
- Added separate success and error messages.
- Verified successful JDBC connectivity to PostgreSQL.
- Tested error handling by temporarily stopping the PostgreSQL service.
- Restarted PostgreSQL and verified restored database connectivity.
- Verified that all five existing JUnit tests passed after implementing DatabaseConnection.
- Verified that all four original plant calculations remained correct.
- Updated DESIGN.md with JDBC implementation, connection verification and design decisions.
- Verified all nine technical acceptance criteria.

#### Connection Test Results

| Test | Database Status | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| Positive Test | Online | Successful connection | Connection established and validated | Passed |
| Negative Test | Offline | Controlled error handling | SQLException caught and error message displayed | Passed |
| Recovery Test | Restarted | Successful connection restored | Connection established and validated | Passed |

All three manual database connection tests passed.

The application completed all three tests with exit code 0.

The separate condition where Connection.isValid() returns false has not been independently tested.

#### What I Learned and Reinforced

- How JDBC enables communication between Java and relational databases.
- How to configure the PostgreSQL JDBC driver using Maven.
- How a JDBC connection URL is structured.
- How to retrieve environment variables using System.getenv().
- Why database credentials should be stored outside the source code.
- How DriverManager establishes database connections.
- How Connection represents an active database connection.
- How to return a Connection object from a method.
- How checked exceptions are declared using throws SQLException.
- How try-with-resources automatically closes JDBC resources.
- The difference between conditional handling using if-else and exception handling using try-catch.
- How Connection.isValid() verifies connection validity.
- The difference between System.out and System.err.
- How positive, negative and recovery testing verify application behavior.
- How centralized database connectivity supports separation of concerns and code reuse.

#### Challenges

- Configuring the PostgreSQL JDBC dependency in the correct section of pom.xml.
- Configuring and verifying environment variables.
- Understanding how to return a Connection object.
- Understanding the difference between static methods and instance methods.
- Understanding how try-with-resources manages database connections.
- Distinguishing between an invalid connection and a SQLException.
- Implementing appropriate success and error messages.

#### Solutions

- Reviewed the Maven dependency structure and verified the JDBC dependency.
- Configured environment variables outside the Java source code.
- Verified credential availability without displaying the database password.
- Implemented a separate DatabaseConnection class with a public instance method.
- Used DriverManager.getConnection() to establish database connections.
- Applied try-with-resources to manage the connection lifecycle.
- Used if-else to handle connection validation results.
- Used try-catch to handle SQL exceptions.
- Used System.err to display controlled error messages.
- Performed positive, negative and recovery tests without modifying the source code or database credentials.
- Verified existing plant calculations through automated tests and manual program execution.

#### Next Steps

- Implement the PlantRepository class.
- Implement CRUD operations using JDBC.
- Use PreparedStatement for parameterized SQL queries.
- Use ResultSet to retrieve database records.
- Map database records to the appropriate plant subclasses.
- Handle automatically generated database identifiers.
- Implement repository-level SQL exception handling.
- Create a reusable database/seed.sql script for the four original plants.
- Verify plant persistence and retrieval through Java.
- Continue development on the feature/database branch.
