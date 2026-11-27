package org.ystinov.lab2.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Database {

    private final Properties properties = new Properties();

    public Database() {
        try (InputStream input = Database.class.getResourceAsStream("/database.properties")) {
            if (input == null) {
                throw new IllegalStateException("Не найден database.properties");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать настройки БД", e);
        }
    }

    // Каждый вызов открывает новое соединение. Репозиторий закрывает его после запроса.
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                properties.getProperty("url"),
                properties.getProperty("username"),
                properties.getProperty("password")
        );
    }
}
