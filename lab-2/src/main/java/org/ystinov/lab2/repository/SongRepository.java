package org.ystinov.lab2.repository;

import org.ystinov.lab2.entity.Song;
import java.util.List;

public interface SongRepository {

    int save(Song song);

    Song findById(int id);

    // Поиск по второму полю — title; null, если ничего не найдено.
    Song findByField(String title);

    List<Song> findAll();

    boolean update(Song song);

    void deleteById(int id);
}