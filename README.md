# coursera-db-codes

Small Java examples from database coursework. There is no build file yet: each group below is meant to be compiled on its own.

## What is here

| Files | Package | What it does |
| --- | --- | --- |
| `BankingSystem.java` | default | Console banking demo: accounts, deposits, withdrawals, stored in MySQL. |
| `LibraryUI.java`, `App.java`, `GridController.java`, `HBoxController.java`, `PrimaryController.java`, `SecondaryController.java`, `VBoxController.java`, `Book.java`, `User.java` | `com.mylibrary` | JavaFX library app: search and edit books in a MySQL database, with three sample scenes. |
| `Database.java`, `Customer.java` | `com.example` | Minimal JDBC connection helper and a customer record. |

The `BankingSystem` file without an extension is an older copy of `BankingSystem.java` and does not compile; it has been removed.

## Database settings

Nothing is hardcoded any more. Every example reads its connection from the environment:

| Variable | Meaning | Default |
| --- | --- | --- |
| `MYSQL_URL` | JDBC URL | `jdbc:mysql://localhost:3306/<database>` |
| `MYSQL_USER` | Database user | `root` |
| `MYSQL_PASSWORD` | Database password | none, the program stops if it is missing |

For example:

```bash
export MYSQL_URL='jdbc:mysql://localhost:3306/LibraryDB'
export MYSQL_USER=root
export MYSQL_PASSWORD='...'
```

## Running

The JavaFX part needs the JavaFX SDK on the module path; `App.java` is the entry point. The banking demo and `Database.java` need only the MySQL Connector/J jar on the classpath.

```bash
javac --module-path "$JAVAFX_LIB" --add-modules javafx.controls,javafx.fxml com/mylibrary/*.java
java --module-path "$JAVAFX_LIB" --add-modules javafx.controls,javafx.fxml com.mylibrary.App
```

## Known gaps

- No build file, and the sources live in three different packages, so a single Maven or Gradle module needs a small restructure first.
- `LibraryUI` searches the loaded list in memory rather than in SQL, and it still has TODO notes.
