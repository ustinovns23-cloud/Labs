package org.ystinov.lab2.entity;

import java.util.Objects;

public class Song {

    private final int id;
    private String title;
    private int lengthSeconds;

    // Для новой записи id ещё не выдан базой данных.
    public Song(String title, int lengthSeconds) {
        this(0, title, lengthSeconds);
    }

    public Song(int id, String title, int lengthSeconds) {
        this.id = id;
        setTitle(title);
        setLengthSeconds(lengthSeconds);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getLengthSeconds() {
        return lengthSeconds;
    }

    public void setTitle(String title) {
        Objects.requireNonNull(title, "Название не должно быть null");

        if (title.isBlank()) {
            throw new IllegalArgumentException(
                    "Название не должно быть пустым"
            );
        }

        this.title = title;
    }

    public void setLengthSeconds(int lengthSeconds) {
        if (lengthSeconds < 0) {
            throw new IllegalArgumentException(
                    "Длительность не может быть отрицательной"
            );
        }

        this.lengthSeconds = lengthSeconds;
    }

    @Override
    public String toString() {
        return "Песня{номер=" + id +
                ", название='" + title + '\'' +
                ", длительность в секундах=" + lengthSeconds +
                '}';
    }
}
