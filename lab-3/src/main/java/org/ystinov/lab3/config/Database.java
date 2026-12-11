package org.ystinov.lab3.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Database {

    private final Properties properties = new Properties(); // объект Properties для хранения настроек в виде пар «ключ — значение». final — полю нельзя присвоить другой объект Properties

    public Database() { // InputStream input — переменная, через которую читаются байты файла.
        try (InputStream input = Database.class.getResourceAsStream("/database.properties")) {
            if (input == null) {
                throw new IllegalStateException("Не найден database.properties");
            }
            properties.load(input); // Чтение настроек
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать настройки БД", e);
        }
    }

    // Каждый вызов открывает новое соединение. Репозиторий закрывает его после запроса.
    public Connection getConnection() throws SQLException { // throws — объявляет возможные исключения метода; throw — непосредственно выбрасывает исключение.
        // SQLException — проверяемое исключение
        return DriverManager.getConnection( // класс, для открытия соединения с базой данных
                properties.getProperty("url"),
                properties.getProperty("username"),
                properties.getProperty("password")
        );
    }
}
