# Greenest - Design

## Class Diagram

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args)$ void
    }

    class ConsoleMenu {
        -PlantService plantService
        +start() void
    }

    class PlantService {
        -PlantRepository plantRepository
        -WateringRepository wateringRepository
        +getAllPlants() List~Plant~
        +findPlantByName(String name) List~Plant~
        +registerPlant(Plant plant) void
        +updatePlant(Plant plant) void
        +deletePlant(int id) void
        +registerWatering(WateringRecord record) void
        +getWateringHistory(int plantId) List~WateringRecord~
    }

    class Plant {
        <<abstract>>
        -int id
        -String name
        -double height
        #Plant(String name, double height)
        #Plant(int id, String name, double height)
        +getId() int
        +getName() String
        +getHeight() double
        +setName(String name) void
        +setHeight(double height) void
    }

    class LiquidRequirement {
        <<interface>>
        +calculateDailyRequirement()* double
        +getLiquidType()* LiquidType
    }

    class Palm {
        -double LITERS_PER_METER$
        +Palm(String name, double height)
        +Palm(int id, String name, double height)
        +calculateDailyRequirement() double
        +getLiquidType() LiquidType
    }

    class Cactus {
        -double LITERS_PER_DAY$
        +Cactus(String name, double height)
        +Cactus(int id, String name, double height)
        +calculateDailyRequirement() double
        +getLiquidType() LiquidType
    }

    class CarnivorousPlant {
        -double LITERS_PER_METER$
        -double BASE_LITERS_PER_DAY$
        +CarnivorousPlant(String name, double height)
        +CarnivorousPlant(int id, String name, double height)
        +calculateDailyRequirement() double
        +getLiquidType() LiquidType
    }

    class LiquidType {
        <<enumeration>>
        TAP_WATER
        MINERAL_WATER
        PROTEIN_DRINK
    }

    class DatabaseConnection {
        -String URL$
        -String USER$
        -String PASSWORD$
        +getConnection() Connection
    }

    class PlantRepository {
        -DatabaseConnection databaseConnection
        +findAll() List~Plant~
        +findByName(String name) List~Plant~
        +save(Plant plant) void
        +update(Plant plant) void
        +delete(int id) void
    }

    class WateringRecord {
        -int id
        -int plantId
        -LocalDate wateringDate
        -LiquidType liquidType
        -double amount
        +WateringRecord(int plantId, LocalDate wateringDate, LiquidType liquidType, double amount)
        +WateringRecord(int id, int plantId, LocalDate wateringDate, LiquidType liquidType, double amount)
        +getId() int
        +getPlantId() int
        +getWateringDate() LocalDate
        +getLiquidType() LiquidType
        +getAmount() double
    }

    class WateringRepository {
        -DatabaseConnection databaseConnection
        +save(WateringRecord record) void
        +findByPlantId(int plantId) List~WateringRecord~
    }

    Plant ..|> LiquidRequirement
    Plant <|-- Palm
    Plant <|-- Cactus
    Plant <|-- CarnivorousPlant

    LiquidRequirement ..> LiquidType

    Main ..> ConsoleMenu
    Main ..> PlantService
    Main ..> PlantRepository
    Main ..> WateringRepository
    Main ..> DatabaseConnection

    ConsoleMenu --> PlantService
    PlantService --> PlantRepository
    PlantService --> WateringRepository
    PlantService ..> Plant
    PlantService ..> WateringRecord

    PlantRepository --> DatabaseConnection
    PlantRepository ..> Plant

    WateringRepository --> DatabaseConnection
    WateringRepository ..> WateringRecord

    Plant "1" -- "0..*" WateringRecord
    WateringRecord --> LiquidType
```

The class diagram represents the intended application architecture, including classes and relationships that have not yet been implemented.

## Class Responsibilities

| Class | Responsibility |
|---|---|
| Main | Application startup and initialization |
| ConsoleMenu | User interaction and menu navigation |
| PlantService | Business logic and input validation |
| Plant | Shared plant attributes and methods |
| Palm | Palm-specific liquid requirements |
| Cactus | Cactus-specific liquid requirements |
| CarnivorousPlant | Carnivorous plant-specific liquid requirements |
| LiquidRequirement | Contract for liquid requirement calculations |
| LiquidType | Available liquid types |
| DatabaseConnection | Establishing reusable JDBC connections and centralizing database connection configuration |
| PlantRepository | Plant database operations |
| WateringRecord | Individual watering event |
| WateringRepository | Watering journal database operations |

## Architecture

- Presentation Layer: ConsoleMenu
- Business Logic Layer: PlantService
- Domain Model: Plant, Palm, Cactus, CarnivorousPlant, LiquidRequirement, LiquidType, WateringRecord
- Data Access Layer: DatabaseConnection, PlantRepository, WateringRepository
- Database: PostgreSQL

## Liquid Requirements

| Plant Type | Daily Requirement | Liquid Type |
|---|---|---|
| Palm | 0.5 * height | Tap water |
| Cactus | 0.02 liters | Mineral water |
| CarnivorousPlant | 0.1 + 0.2 * height | Protein drink |

Height is measured in meters.
Daily liquid requirements are measured in liters.

## Calculation Constants

| Class | Constant | Value | Unit |
|---|---|---|---|
| Palm | LITERS_PER_METER | 0.5 | Liters per meter per day |
| Cactus | LITERS_PER_DAY | 0.02 | Liters per day |
| CarnivorousPlant | LITERS_PER_METER | 0.2 | Liters per meter per day |
| CarnivorousPlant | BASE_LITERS_PER_DAY | 0.1 | Liters per day |

All calculation constants are declared as `private static final double` and follow the UPPER_SNAKE_CASE naming convention.

The constants are defined in their respective plant subclasses.

All plant-specific liquid requirement calculations have been implemented using named constants and verified through JUnit tests.

## Calculation Verification

| Plant | Height (m) | Daily Requirement (L/day) | Liquid Type |
|---|---:|---:|---|
| Laura | 5.0 | 2.5 | TAP_WATER |
| Olof | 1.0 | 0.5 | TAP_WATER |
| Igge | 0.2 | 0.02 | MINERAL_WATER |
| Meatloaf | 0.7 | 0.24 | PROTEIN_DRINK |

All four original plants have been verified through program execution.

Five automated JUnit tests verify the liquid requirement calculations across all three plant types. All five tests pass using Maven.

## Database Schema

### Database Configuration

| Property | Value |
|---|---|
| Database Management System | PostgreSQL |
| Database Name | greenest |
| Database User | greenest_user |
| Host | localhost |
| Port | 5432 |
| Schema | public |
| Encoding | UTF8 |

### Plants Table

| Column | Data Type | Constraints |
|---|---|---|
| id | integer | Primary Key, Generated Always as Identity |
| name | character varying(100) | NOT NULL |
| plant_type | character varying(50) | NOT NULL |
| height | double precision | NOT NULL, CHECK (height > 0) |

Plant heights are stored in meters.

Plant types are represented using the following values:

- CACTUS
- PALM
- CARNIVOROUS_PLANT

### Database Constraints

- Primary Key ensures that each plant has a unique identifier.
- Identity automatically generates plant identifiers.
- NOT NULL prevents required columns from containing null values.
- The check_plant_height constraint prevents zero and negative plant heights.

### Database Scripts

The database structure is defined in `database/schema.sql`, allowing the plants table to be recreated in another PostgreSQL environment.

The target database and appropriate database user must be configured before executing the schema script.

### Database Verification

The local database connection has been verified using greenest_user.

Successful SQL operations have verified plant insertion, retrieval and deletion.

Database constraint testing confirmed that zero and negative plant heights are rejected.

All four original plants have been inserted into the database.

## JDBC Implementation

### JDBC Dependency

Java Database Connectivity (JDBC) is used to establish communication between the Java application and PostgreSQL.

The PostgreSQL JDBC driver is managed through Maven and declared in `pom.xml`.

| Property | Value |
|---|---|
| Group ID | org.postgresql |
| Artifact ID | postgresql |
| Version | 42.7.15 |
| Scope | Compile (default) |

The dependency has been verified using `mvn dependency:tree`.

The project compiles successfully with the PostgreSQL JDBC dependency, and all five existing JUnit tests pass.

### JDBC Connection URL

The application uses the following JDBC connection URL:

`jdbc:postgresql://localhost:5432/greenest`

| Component | Purpose |
|---|---|
| jdbc | Java Database Connectivity protocol prefix |
| postgresql | Database-specific JDBC subprotocol |
| localhost | Database server hostname |
| 5432 | PostgreSQL server port |
| greenest | Target database name |

The JDBC connection URL is centralized in the DatabaseConnection class.

### Environment Variables

Database credentials are stored outside the Java source code using environment variables.

| Environment Variable | Purpose |
|---|---|
| GREENEST_DB_USER | Database username |
| GREENEST_DB_PASSWORD | Database password |

The environment variables are configured locally in Windows and retrieved using `System.getenv()`.

Each development environment must configure its own database credentials before running the application.

Database passwords must not be hardcoded, printed in the console or committed to the Git repository.

Environment variables separate credentials from source code but do not provide encrypted secret storage.

### DatabaseConnection Class

The DatabaseConnection class centralizes the configuration and creation of JDBC connections.

| Attribute | Data Type | Responsibility |
|---|---|---|
| URL | String | Stores the JDBC connection URL |
| USER | String | Stores the database username retrieved from an environment variable |
| PASSWORD | String | Stores the database password retrieved from an environment variable |

All three attributes are declared as `private static final String`.

The class imports the following JDBC classes:

- `java.sql.Connection`
- `java.sql.DriverManager`
- `java.sql.SQLException`

The public instance method `getConnection()` establishes and returns a JDBC Connection using `DriverManager.getConnection()`.

The method declares `throws SQLException`, allowing the calling code to handle database connection failures.

Each successful invocation creates a database connection that must be closed by the caller when it is no longer needed.

The DatabaseConnection class does not perform plant queries, business logic or user interaction.

PlantRepository and WateringRepository will reuse this class to establish database connections for their respective database operations.

### Resource Management

JDBC connections are managed using try-with-resources.

The current implementation in Main obtains a Connection through the DatabaseConnection instance and declares it as a resource in a try-with-resources statement.

The connection is automatically closed when execution leaves the try block, including when an exception occurs.

This reduces the risk of resource leaks and avoids the need to manually close the connection.

Future repository implementations will also use try-with-resources to manage JDBC resources, including:

- Connection
- PreparedStatement
- ResultSet

### SQL Exception Handling

Database connection failures are handled using `SQLException`.

The DatabaseConnection class propagates SQL exceptions to the calling code rather than returning null or silently ignoring connection failures.

Main catches SQLException and displays a controlled error message using `System.err`.

The current error message is:

`A database connection error occurred!`

This prevents an unhandled database connection exception from terminating the current demonstration program unexpectedly.

Detailed exception information and database credentials are not displayed to the user.

SQL exception handling for repository operations and service-level error management will be implemented as those layers are developed.

### Connection Validation

The application validates an established JDBC connection using `Connection.isValid(2)`.

The timeout argument specifies a maximum validation wait of two seconds.

The validation result is stored in a boolean variable named `isConnected`.

If the connection is valid, the application displays:

`Connected to Greenest!`

If the connection is invalid, the application displays:

`Database connection is invalid!`

If a SQLException occurs during connection creation, validation or resource closure, the catch block displays:

`A database connection error occurred!`

Connection validation is currently implemented in Main for demonstration and verification purposes.

## JDBC Connection Verification

Three manual tests have been performed to verify database connectivity, controlled exception handling and connection recovery.

### Positive Test

PostgreSQL was running when the Java application was executed.

The application successfully established and validated a JDBC connection to the greenest database.

The following confirmation message was displayed:

`Connected to Greenest!`

All four original plant calculations remained correct, and the application finished with exit code 0.

### Negative Test

The local PostgreSQL service was temporarily stopped to simulate an unavailable database.

The Java application was executed without modifying the source code or database credentials.

The SQLException was caught, and the application displayed:

`A database connection error occurred!`

The application continued executing the existing plant calculations without an uncontrolled crash or displayed stack trace.

The application finished with exit code 0.

### Recovery Test

The PostgreSQL service was restarted after the negative test.

The Java application was executed again without modifying the source code.

The database connection was successfully restored, and the application displayed:

`Connected to Greenest!`

All four original plant calculations remained correct, and the application finished with exit code 0.

### Connection Test Results

| Test | Database Status | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| Positive Test | Online | Successful connection | Connection established and validated | Passed |
| Negative Test | Offline | Controlled error handling | SQLException caught and error message displayed | Passed |
| Recovery Test | Restarted | Successful connection restored | Connection established and validated | Passed |

All three manual database connection tests passed.

The negative test verified SQLException handling when PostgreSQL was unavailable. The separate condition where `Connection.isValid()` returns false has not yet been independently tested.

The existing plant calculations were verified during all three tests.

The plant objects are currently created directly in Main. Retrieving plant information from PostgreSQL will be implemented through PlantRepository.

These connection tests are manual verification tests and are separate from the five automated JUnit calculation tests.

## Design Decisions

### Encapsulation

Plant attributes are private and accessed through public getters and setters where appropriate.

### Inheritance

Plant is an abstract superclass containing common attributes and methods shared by all plant subclasses.

### Interfaces

LiquidRequirement defines a common contract for calculating daily liquid requirements and identifying liquid types.

### Polymorphism

Each plant subclass provides its own implementation of the methods defined by LiquidRequirement.

### Calculation Constants

Named constants are used for fixed calculation values to avoid magic numbers and improve readability, consistency and maintainability.

The constants are declared using:

- `private` to restrict direct access to the declaring class.
- `static` to associate each constant with its class rather than individual objects.
- `final` to prevent reassignment.
- `double` to represent decimal liquid requirement values.

Each plant subclass defines its own calculation constants because liquid requirements differ between plant types.

The fixed base requirement and the height-dependent requirement in CarnivorousPlant are represented by separate constants.

### Separation of Concerns

User interaction, business logic, domain models and database operations are separated into different classes in the intended architecture.

Database connection configuration and connection creation are centralized in DatabaseConnection.

Database queries will be implemented in repository classes rather than in domain model classes or the presentation layer.

Main currently contains demonstration code for verifying plant calculations and database connectivity.

### Extensibility

New plant types can be introduced by extending Plant and implementing the required liquid calculation methods without modifying existing plant calculations.

Plant registration and database mapping may require additional changes when introducing new plant types.

### Database Design

PostgreSQL is used to persist plant information.

The plants table stores plant identifiers, names, types and heights.

Plant identifiers are automatically generated by PostgreSQL using an identity column.

Database constraints protect data integrity by enforcing unique identifiers, required values and positive plant heights.

Daily liquid requirements and liquid types are calculated by the Java domain model rather than stored as redundant database values.

Watering records will be stored in a separate related table and reference their associated plant through a foreign key.

Database credentials must be stored outside the source code.

A dedicated database user is used instead of the PostgreSQL administrator account.

### Centralized Database Connectivity

DatabaseConnection provides a reusable method for establishing JDBC connections.

Centralizing connection configuration avoids duplicating the JDBC URL, credential retrieval and connection creation logic across repository classes.

The `getConnection()` method is implemented as an instance method, allowing DatabaseConnection objects to be supplied to repository classes.

Repository classes will be responsible for executing database operations and managing the connections they obtain.

### Credential Management

Database credentials are retrieved from environment variables rather than hardcoded into Java source files.

This separates database authentication information from application source code and allows different development environments to use their own credentials.

The dedicated database user reduces the need to run the application using PostgreSQL administrator credentials.

Actual database passwords must remain outside the Git repository.

### JDBC Resource Management

Try-with-resources is used to automatically close JDBC resources after use.

The class or method that obtains a database connection is responsible for managing its lifecycle.

DatabaseConnection returns an open connection rather than closing it before the caller can perform database operations.

Future repository implementations will apply the same resource management approach to connections, prepared statements and result sets.

### Exception Handling

DatabaseConnection propagates SQLException to the calling code.

The current demonstration in Main handles connection failures using a try-catch statement and displays a controlled error message.

This separates connection creation from decisions about how database errors should be presented or handled.

Connection validity is checked separately from exception handling because an established connection can become invalid without necessarily producing an exception during validation.

Repository-level and service-level exception handling will be refined as the application architecture is implemented.

### Database Connection Testing

Database connectivity has been verified through positive, negative and recovery testing.

Testing both available and unavailable database conditions verifies that the application can establish connections and handle connection failures in a controlled manner.

The recovery test confirms that the application can establish a new connection after PostgreSQL becomes available again.

### Pending Design Details

- Generated database ID handling
- Input validation rules
- Repository-level and service-level SQL exception handling
- Repository method signatures
- Database mapping
- PreparedStatement and ResultSet implementation
- Plant seed data script
- Watering journal queries