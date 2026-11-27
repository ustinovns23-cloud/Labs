package org.ystinov.lab2;

import org.ystinov.lab2.config.Database;
import org.ystinov.lab2.entity.Song;
import org.ystinov.lab2.repository.SongRepository;
import org.ystinov.lab2.repository.JdbcSongRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

// Требует запущенной БД: mvn test -Dlab2.integration=true
@EnabledIfSystemProperty(named = "lab2.integration", matches = "true")
class JdbcSongRepositoryTest {

    @Test
    void checksCrudAndRepeatedOperations() {
        Database database = new Database();
        SongRepository repository = new JdbcSongRepository(database);
        // Кавычки в названии должны сохраняться как текст, а не как SQL.
        String title = "Test ' OR 1=1 -- " + UUID.randomUUID();
        int id = repository.save(new Song(title, 100));

        try {
            assertTrue(id > 0);
            Song song = repository.findById(id);
            assertNotNull(song);
            assertEquals(title, song.getTitle());
            assertEquals(100, song.getLengthSeconds());
            assertEquals(id, repository.findByField(title).getId());
            assertTrue(repository.findAll().stream().anyMatch(item -> item.getId() == id));

            for (int i = 0; i < 10; i++) {
                assertEquals(title, repository.findById(id).getTitle());
                assertEquals(id, repository.findByField(title).getId());
            }

            song.setTitle(title + " updated");
            song.setLengthSeconds(200);
            assertTrue(repository.update(song));
            assertTrue(repository.update(song));
            assertEquals(song.getTitle(), repository.findById(id).getTitle());
            assertEquals(200, repository.findById(id).getLengthSeconds());
            assertNull(repository.findByField(title));

            repository.deleteById(id);
            repository.deleteById(id);
            assertNull(repository.findById(id));
            assertFalse(repository.update(song));
            assertFalse(repository.findAll().stream().anyMatch(item -> item.getId() == id));
        } finally {
            repository.deleteById(id);
        }
    }
}
