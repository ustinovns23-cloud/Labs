package org.ystinov.lab2.repository;

import org.ystinov.lab2.config.Database;
import org.ystinov.lab2.entity.Song;
import org.ystinov.lab2.exception.RepositoryException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JdbcSongRepository implements SongRepository {

    private final Database database;

    public JdbcSongRepository(Database database) {
        this.database = database;
        createTable();
    }

    private void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS song (
                    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                    title TEXT NOT NULL CHECK (btrim(title) <> ''),
                    length_seconds INTEGER NOT NULL CHECK (length_seconds >= 0)
                )
                """;
// btrim убирает обычные пробелы по краям. После этого название не должно быть пустой строкой. <> означает «не равно».
// IDENTITY обеспечивает автоматическую нумерацию через связанную последовательность.
//GENERATED ALWAYS означает, что значение обычно генерирует БД;

        try (Connection connection = database.getConnection();
             Statement statement = connection.createStatement()) { // Statement нужен для запросов без подставляемых значений
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            throw new RepositoryException("Не удалось создать таблицу song", e);
        }
    }

    @Override
    public int save(Song song) {

        String sql = """
                INSERT INTO song (title, length_seconds)
                VALUES (?, ?)
                RETURNING id
                """; // ? применяется для значений.

        try (Connection connection = database.getConnection();
             PreparedStatement statement = // PreparedStatement — запрос с параметрами, значения передаются отдельно от SQL-команды
                     connection.prepareStatement(sql)) {

            statement.setString(1, song.getTitle());
            statement.setInt(2, song.getLengthSeconds());

            try (ResultSet result = statement.executeQuery()) { // 	ResultSet — строки результата

                if (result.next()) {
                    return result.getInt("id");
                }

                throw new RepositoryException(
                        "База данных не вернула id песни"
                );
            }

        } catch (SQLException e) {
            throw new RepositoryException(
                    "Не удалось сохранить песню",
                    e
            );
        }
    }

    @Override
    public Song findById(int id) {

        return findOne(
                """
                SELECT id, title, length_seconds
                FROM song
                WHERE id = ?
                """,
                id
        );
    }

    @Override
    public Song findByField(String title) {

        return findOne(
                """
                SELECT id, title, length_seconds
                FROM song
                WHERE title = ?
                ORDER BY id
                LIMIT 1
                """,
                title
        ); // ORDER BY id сортирует по номеру по возрастанию.
        // LIMIT 1 оставляет максимум одну строку. Названия песен могут повторяться, поэтому выбирается совпадение с наименьшим номером.
    }

    // Общая часть поиска: выполняем запрос и возвращаем одну песню или null.
    private Song findOne(String sql, Object parameter) {
        try (Connection connection = database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setObject(1, parameter);

            try (ResultSet result = statement.executeQuery()) { // объект для чтения результата запроса

                if (result.next()) {
                    return mapSong(result);
                }

                return null;
            }

        } catch (SQLException e) {
            throw new RepositoryException(
                    "Не удалось найти песню",
                    e
            );
        }
    }

    @Override
    public List<Song> findAll() {

        List<Song> songs = new ArrayList<>();

        String sql = """
                SELECT id, title, length_seconds
                FROM song
                ORDER BY id
                """;

        try (Connection connection = database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                songs.add(mapSong(result));
            }

            return songs;

        } catch (SQLException e) {
            throw new RepositoryException(
                    "Не удалось получить список песен",
                    e
            );
        }
    }

    @Override
    public boolean update(Song song) {

        String sql = """
                UPDATE song
                SET title = ?, length_seconds = ?
                WHERE id = ?
                """;

        try (Connection connection = database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, song.getTitle());
            statement.setInt(2, song.getLengthSeconds());
            statement.setInt(3, song.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RepositoryException(
                    "Не удалось обновить песню",
                    e
            );
        }
    }

    @Override
    public void deleteById(int id) {

        String sql = """
                DELETE FROM song
                WHERE id = ?
                """;

        try (Connection connection = database.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RepositoryException(
                    "Не удалось удалить песню",
                    e
            );
        }
    }

    private Song mapSong(ResultSet result) throws SQLException {

        return new Song(
                result.getInt("id"),
                result.getString("title"),
                result.getInt("length_seconds")
        );
    }

}
