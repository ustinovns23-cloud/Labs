package org.ystinov.lab2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.ystinov.lab2.config.Database;
import org.ystinov.lab2.entity.Song;
import org.ystinov.lab2.repository.JdbcSongRepository;
import org.ystinov.lab2.repository.SongRepository;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        Database database = new Database();
        SongRepository repository = new JdbcSongRepository(database);

        // Create: сохраняем песню и получаем выданный базой id.
        int id = repository.save(new Song("Пример песни", 210));
        log.info("Песня сохранена. Номер: {}", id);

        // Read: поиск по id, названию и получение всех песен.
        Song song = repository.findById(id);
        log.info("Поиск по номеру: {}", song);
        log.info("Поиск по названию: {}", repository.findByField("Пример песни"));
        log.info("Все песни: {}", repository.findAll());

        // Update: повторное обновление оставляет те же значения.
        song.setTitle("Обновлённая песня");
        song.setLengthSeconds(240);
        log.info("Песня обновлена: {}", repository.update(song) ? "да" : "нет");
        log.info("Повторное обновление успешно: {}", repository.update(song) ? "да" : "нет");
        log.info("После обновления: {}", repository.findById(id));

        // Delete: повторное удаление безопасно.
        repository.deleteById(id);
        repository.deleteById(id);
        Song deletedSong = repository.findById(id);
        log.info("После двух удалений: {}", deletedSong == null ? "песня не найдена" : deletedSong);
        log.info("Обновление отсутствующей записи успешно: {}", repository.update(song) ? "да" : "нет");
    }
}
