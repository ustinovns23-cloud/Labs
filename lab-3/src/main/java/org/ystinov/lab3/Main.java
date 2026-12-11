package org.ystinov.lab3;

import io.javalin.Javalin;
import io.javalin.json.JavalinJackson3;
import org.ystinov.lab3.config.Database;
import org.ystinov.lab3.controller.SongController;
import org.ystinov.lab3.exception.SongNotFoundException;
import org.ystinov.lab3.repository.JdbcSongRepository;
import org.ystinov.lab3.repository.SongRepository;
import org.ystinov.lab3.service.SongService;
import org.ystinov.lab3.service.SongServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.JacksonException;

import java.util.Map;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        Database database = new Database();
        SongRepository repository = new JdbcSongRepository(database);
        SongService service = new SongServiceImpl(repository);
        SongController controller = new SongController(service);

        Javalin app = Javalin.create(config -> {
            config.jsonMapper(new JavalinJackson3());

            config.routes.get("/songs", controller::getAllSongs);
            config.routes.get("/songs/search", controller::getSongByTitle);
            config.routes.get("/songs/{id}", controller::getSongById);
            config.routes.post("/songs", controller::createSong);
            config.routes.put("/songs/{id}", controller::updateSong);
            config.routes.delete("/songs/{id}", controller::deleteSong);

            config.routes.exception(SongNotFoundException.class, (exception, ctx) -> {
                ctx.status(404).json(Map.of("error", exception.getMessage()));
            });
            config.routes.exception(IllegalArgumentException.class, (exception, ctx) -> {
                ctx.status(400).json(Map.of("error", exception.getMessage()));
            });
            config.routes.exception(JacksonException.class, (exception, ctx) -> {
                ctx.status(400).json(Map.of("error", "Некорректный JSON"));
            });
            config.routes.exception(IllegalStateException.class, (exception, ctx) -> {
                log.error("Ошибка работы с базой данных", exception);
                ctx.status(500).json(Map.of("error", "Ошибка работы с базой данных"));
            });
        });

        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "7070"));
        app.start(port);
    }
}

