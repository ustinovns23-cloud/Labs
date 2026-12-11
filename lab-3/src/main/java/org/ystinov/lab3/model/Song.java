package org.ystinov.lab3.model;

public class Song {

    private final int id;
    private String title;
    private int lengthSeconds;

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
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не должно быть пустым");
        }

        this.title = title;
    }

    public void setLengthSeconds(int lengthSeconds) {
        if (lengthSeconds < 0) {
            throw new IllegalArgumentException("Длительность не может быть отрицательной");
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
