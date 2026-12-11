package org.ystinov.lab3.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.ystinov.lab3.exception.SongNotFoundException;
import org.ystinov.lab3.model.Song;
import org.ystinov.lab3.repository.SongRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SongServiceTest {
    @Mock
    private SongRepository songRepository;

    @InjectMocks
    private SongServiceImpl songService;

    @Test
    void findById_shouldReturnSong_whenExists() {
        Song song = new Song(1, "Song", 210);
        when(songRepository.findById(1)).thenReturn(Optional.of(song));

        Song result = songService.findById(1);

        assertEquals(song, result);
        verify(songRepository).findById(1);
    }

    @Test
    void findById_shouldThrowException_whenNotFound() {
        when(songRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(SongNotFoundException.class, () -> songService.findById(99));
        verify(songRepository).findById(99);
    }

    @Test
    void findByField_shouldReturnSong_whenExists() {
        Song song = new Song(1, "Song", 210);
        when(songRepository.findByField("Song")).thenReturn(Optional.of(song));

        Song result = songService.findByField("Song");

        assertEquals(song, result);
        verify(songRepository).findByField("Song");
    }

    @Test
    void findByField_shouldThrowException_whenNotFound() {
        when(songRepository.findByField("Missing")).thenReturn(Optional.empty());

        assertThrows(SongNotFoundException.class, () -> songService.findByField("Missing"));
        verify(songRepository).findByField("Missing");
    }

    @Test
    void save_shouldReturnId() {
        when(songRepository.save(any(Song.class))).thenReturn(10);

        assertEquals(10, songService.save("Song", 210));
        verify(songRepository).save(any(Song.class));
    }

    @Test
    void update_shouldUpdate_whenExists() {
        Song song = new Song(1, "Updated", 240);
        when(songRepository.findById(1)).thenReturn(Optional.of(song));
        when(songRepository.update(song)).thenReturn(true);

        songService.update(song);

        verify(songRepository).findById(1);
        verify(songRepository).update(song);
    }

    @Test
    void update_shouldThrowException_whenNotFound() {
        Song song = new Song(99, "Updated", 240);
        when(songRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(SongNotFoundException.class, () -> songService.update(song));
        verify(songRepository, never()).update(song);
    }

    @Test
    void deleteById_shouldCallRepository() {
        songService.deleteById(1);

        verify(songRepository).deleteById(1);
    }

    @Test
    void findAll_shouldReturnList() {
        List<Song> songs = List.of(new Song(1, "First", 100), new Song(2, "Second", 200));
        when(songRepository.findAll()).thenReturn(songs);

        assertEquals(songs, songService.findAll());
        verify(songRepository).findAll();
    }
}
