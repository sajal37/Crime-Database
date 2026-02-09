# Crime Database

Console-based crime database system with user auth, case tracking, and suspect management.

## Requirements
- Java 11+
- Maven 3.8+

## Quick Start (SQLite, default)
This project runs out-of-the-box using an embedded SQLite database stored at `./data/crime.db`.
Tables are created automatically on first run.

```bash
mvn -q -DskipTests package
mvn -q exec:java
```

To reset the local database, delete `data/crime.db`.

## Configuration (MySQL or Custom JDBC)
You can point the app at any JDBC database via environment variables or JVM system properties.

Environment variables:
- `CRIMEDB_URL`
- `CRIMEDB_USER`
- `CRIMEDB_PASSWORD`

PowerShell example:
```powershell
$env:CRIMEDB_URL="jdbc:mysql://localhost:3306/crime_db"
$env:CRIMEDB_USER="root"
$env:CRIMEDB_PASSWORD="your_password"
mvn -q exec:java
```

JVM system properties example:
```bash
mvn -q exec:java -Dcrimedb.url="jdbc:mysql://localhost:3306/crime_db" -Dcrimedb.user="root" -Dcrimedb.password="your_password"
```

## Notes
- Passwords are stored in plain text in the database. This is for demo/learning purposes only.
- The schema is initialized automatically for SQLite and MySQL-compatible databases.
