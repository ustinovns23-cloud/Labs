package org.ystinov.lab3.controller;

import io.javalin.http.BadRequestResponse;
import io.javalin.http.Context;
import org.ystinov.lab3.model.Song;
import org.ystinov.lab3.service.SongService;
import tools.jackson.databind.JsonNode;

import java.util.Map;

public class SongController {
    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    public void createSong(Context ctx) {
        Song song = readSong(ctx);
        int id = songService.save(song.getTitle(), song.getLengthSeconds());
        ctx.status(201).header("Location", "/songs/" + id).json(Map.of("id", id));
    }

    public void getSongById(Context ctx) {
        int id = ctx.pathParamAsClass("id", Integer.class).get();
        Song song = songService.findById(id);
        ctx.json(song);
    }

    public void getSongByTitle(Context ctx) {
        String title = ctx.queryParam("title");
        Song song = songService.findByField(title);
        ctx.json(song);
    }

    public void getAllSongs(Context ctx) {
        ctx.json(songService.findAll());
    }

    public void updateSong(Context ctx) {
        int id = ctx.pathParamAsClass("id", Integer.class).get();
        Song song = readSong(ctx);
        Song updatedSong = new Song(id, song.getTitle(), song.getLengthSeconds());
        songService.update(updatedSong);
        ctx.status(204);
    }

    public void deleteSong(Context ctx) {
        int id = ctx.pathParamAsClass("id", Integer.class).get();
        songService.deleteById(id);
        ctx.status(204);
    }

    // Читаем два поля JSON и создаём обычную песню без отдельного класса запроса.
    private Song readSong(Context ctx) {
        JsonNode request = ctx.bodyAsClass(JsonNode.class);
        JsonNode title = request.path("title");
        JsonNode length = request.path("lengthSeconds");
        if (!title.isString() || !length.isIntegralNumber() || !length.canConvertToInt()) {
            throw new BadRequestResponse("Нужны непустое title и целое lengthSeconds >= 0");
        }
        return new Song(title.asString(), length.intValue());
    }

}

