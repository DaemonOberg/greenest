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
| DatabaseConnection | Database connectivity |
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

User interaction, business logic, domain models and database operations are separated into different classes.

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

### Pending Design Details

- Generated database ID handling
- Input validation rules
- SQL exception handling
- Repository method signatures
- Database mapping
- Watering journal queries