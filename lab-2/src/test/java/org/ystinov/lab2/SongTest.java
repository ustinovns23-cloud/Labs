package org.ystinov.lab2;

import org.ystinov.lab2.entity.Song;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SongTest {

    @Test
    void rejectsInvalidTitle() {
        assertThrows(NullPointerException.class, () -> new Song(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new Song(" \t", 100));

        Song song = new Song("Song", 100);
        assertThrows(IllegalArgumentException.class, () -> song.setTitle(""));
        assertEquals("Song", song.getTitle());
    }

    @Test
    void rejectsNegativeLength() {
        assertThrows(IllegalArgumentException.class, () -> new Song("Song", -1));

        Song song = new Song("Song", 100);
        assertThrows(IllegalArgumentException.class, () -> song.setLengthSeconds(-1));
        assertEquals(100, song.getLengthSeconds());
    }

    @Test
    void acceptsZeroLength() {
        assertEquals(0, new Song("Song", 0).getLengthSeconds());
    }
}
