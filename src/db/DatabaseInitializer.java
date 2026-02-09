package db;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void ensureSchema(Connection connection) throws SQLException {
        String url = connection.getMetaData().getURL();
        boolean isSqlite = url != null && url.startsWith("jdbc:sqlite:");

        String createUsers = isSqlite
                ? "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL UNIQUE," +
                "password TEXT NOT NULL" +
                ")"
                : "CREATE TABLE IF NOT EXISTS users (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(100) NOT NULL," +
                "email VARCHAR(255) NOT NULL UNIQUE," +
                "password VARCHAR(255) NOT NULL" +
                ")";

        String createCases = isSqlite
                ? "CREATE TABLE IF NOT EXISTS cases (" +
                "caseId INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT NOT NULL," +
                "description TEXT," +
                "region TEXT," +
                "status TEXT," +
                "suspect TEXT," +
                "urgency TEXT," +
                "date TEXT" +
                ")"
                : "CREATE TABLE IF NOT EXISTS cases (" +
                "caseId INT AUTO_INCREMENT PRIMARY KEY," +
                "title VARCHAR(200) NOT NULL," +
                "description TEXT," +
                "region VARCHAR(100)," +
                "status VARCHAR(50)," +
                "suspect VARCHAR(200)," +
                "urgency VARCHAR(20)," +
                "date VARCHAR(20)" +
                ")";

        String createSuspects = isSqlite
                ? "CREATE TABLE IF NOT EXISTS suspects (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "alias TEXT," +
                "age TEXT," +
                "description TEXT," +
                "crimeType TEXT" +
                ")"
                : "CREATE TABLE IF NOT EXISTS suspects (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(200) NOT NULL," +
                "alias VARCHAR(200)," +
                "age VARCHAR(20)," +
                "description TEXT," +
                "crimeType VARCHAR(100)" +
                ")";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createUsers);
            stmt.execute(createCases);
            stmt.execute(createSuspects);
        }
    }
}
