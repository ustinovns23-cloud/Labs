package org.ystinov.lab3.service;

import org.ystinov.lab3.model.Song;
import org.ystinov.lab3.exception.SongNotFoundException;
import org.ystinov.lab3.repository.SongRepository;
import java.util.List;
import java.util.Optional;

public class SongServiceImpl implements SongService {
    private final SongRepository repository;

    public SongServiceImpl(SongRepository repository) {
        this.repository = repository;
    }

    @Override
    public int save(String title, int lengthSeconds) {
        Song song = new Song(title, lengthSeconds);
        return repository.save(song);
    }

    @Override
    public Song findById(int id) {
        Optional<Song> song = repository.findById(id);
        if (song.isEmpty()) {
            throw new SongNotFoundException("Песня с id=" + id + " не найдена");
        }
        return song.get();
    }

    @Override
    public Song findByField(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не должно быть пустым");
        }
        Optional<Song> song = repository.findByField(title);
        if (song.isEmpty()) {
            throw new SongNotFoundException("Песня с названием '" + title + "' не найдена");
        }
        return song.get();
    }

    @Override
    public List<Song> findAll() {
        return repository.findAll();
    }

    @Override
    public void update(Song song) {
        findById(song.getId());

        if (!repository.update(song)) {
            throw new SongNotFoundException("Песня с id=" + song.getId() + " не найдена");
        }
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }
}

