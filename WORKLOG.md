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