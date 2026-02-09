package db;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:sqlite:./data/crime.db";
    private static final String DEFAULT_USER = "";
    private static final String DEFAULT_PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        String url = resolveSetting("CRIMEDB_URL", "crimedb.url", DEFAULT_URL);
        String user = resolveSetting("CRIMEDB_USER", "crimedb.user", DEFAULT_USER);
        String password = resolveSetting("CRIMEDB_PASSWORD", "crimedb.password", DEFAULT_PASSWORD);

        ensureSqliteDirectory(url);

        Connection connection = user.isBlank()
                ? DriverManager.getConnection(url)
                : DriverManager.getConnection(url, user, password);
        DatabaseInitializer.ensureSchema(connection);
        return connection;
    }

    private static String resolveSetting(String envKey, String propKey, String fallback) {
        String envValue = System.getenv(envKey);
        if (envValue != null && !envValue.isBlank()) {
            return envValue.trim();
        }
        String propValue = System.getProperty(propKey);
        if (propValue != null && !propValue.isBlank()) {
            return propValue.trim();
        }
        return fallback;
    }

    private static void ensureSqliteDirectory(String url) throws SQLException {
        if (!url.startsWith("jdbc:sqlite:")) {
            return;
        }
        String pathValue = url.substring("jdbc:sqlite:".length());
        if (pathValue.isBlank() || pathValue.equals(":memory:")) {
            return;
        }
        Path dbPath = Path.of(pathValue);
        Path parent = dbPath.getParent();
        if (parent == null) {
            return;
        }
        try {
            Files.createDirectories(parent);
        } catch (IOException e) {
            throw new SQLException("Failed to create SQLite directory: " + parent, e);
        }
    }
}
