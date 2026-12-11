package org.ystinov.lab3.repository;

import org.ystinov.lab3.model.Song;
import java.util.List;
import java.util.Optional;

public interface SongRepository {

    int save(Song song);

    Optional<Song> findById(int id);

    // Поиск по второму полю — title; Optional.empty(), если ничего не найдено.
    Optional<Song> findByField(String title);

    List<Song> findAll();

    boolean update(Song song);

    void deleteById(int id);
}
