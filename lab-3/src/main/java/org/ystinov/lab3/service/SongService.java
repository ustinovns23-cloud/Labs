package org.ystinov.lab3.service;
import org.ystinov.lab3.model.Song;
import java.util.List;

public interface SongService {
    int save(String title, int lengthSeconds);
    Song findById(int id);
    Song findByField(String title);
    List<Song> findAll();
    void update(Song song);
    void deleteById(int id);
}

