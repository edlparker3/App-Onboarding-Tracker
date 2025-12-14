# App Onboarding Tracker

Spring Boot + JavaFX desktop application backed by SQLite. Sign in with role-based access, view all onboarding records, and edit them through a native UI. Read/write users can also manage other user accounts.

## Features

- **SQLite persistence** with Spring Data JPA
- **Login screen** with seeded accounts (`admin`/`admin123`, `analyst`/`analyst123`)
- **Role-aware UI**: read-only accounts can view records, read/write accounts can add/edit/delete records, and admin accounts can manage users
- **Record management**: list screen plus dialogs for creating/updating onboarding records
- **RAID log**: capture and edit RAID entries (category, priority, owners, dates, etc.)
- **User management**: add new users and adjust access levels or reset passwords

## Prerequisites

- Java 17+
- JavaFX runtime that matches your OS (Maven uses `os-maven-plugin` to detect the correct classifier automatically)

## Running the app

```bash
mvn spring-boot:run
```

Or build a jar:

```bash
mvn clean package
java -jar target/app-onboarding-tracker-0.0.1-SNAPSHOT.jar
```

The JavaFX UI launches immediately; no browser or separate server is required.

## Default accounts

| Username | Password    | Access       |
|----------|-------------|--------------|
| `admin`  | `test123`   | `ADMIN` |
| `analyst`| `analyst123`| `READ_ONLY`  |

Use the Users tab (visible only to read/write accounts) to create additional accounts or adjust permissions.

## Project layout

```
src/main/java/com/example/onboarding
├── AppOnboardingTrackerApplication.java   # Spring Boot entry
├── OnboardingTrackerFxApplication.java    # JavaFX launcher
├── config/                               # SQLite + seed configuration
├── model/                                # JPA entities
├── repository/                           # Spring Data repositories
├── service/                              # Business logic
└── ui/                                   # JavaFX controllers and dialogs
```

## Notes

- The app stores data in `app-onboarding.db` inside the working directory. Change `spring.datasource.url` if you prefer a different location.
- Maven defaults to the `mac-aarch64` JavaFX classifier. If you build on Windows or Linux, edit `pom.xml` and set `javafx.platform` to the appropriate value (e.g., `win`, `linux`, `linux-aarch64`).
- SQLite schema is managed by Hibernate (`ddl-auto=update`) and seeded via `DataInitializer`.
