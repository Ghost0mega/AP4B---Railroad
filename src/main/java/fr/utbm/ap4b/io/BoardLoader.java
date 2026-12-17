package fr.utbm.ap4b.io;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;

import fr.utbm.ap4b.board.Place;
import fr.utbm.ap4b.board.Line;
import fr.utbm.ap4b.board.Board;
import fr.utbm.ap4b.game.Color;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class BoardLoader {

    private static class BoardJson {
        @JsonProperty("lieux")
        public List<Place> places;

        @JsonProperty("lignes")
        public List<LineJson> lines;
    }

    private static class LineJson {
        public String id;

        @JsonProperty("de")
        public String from;

        @JsonProperty("vers")
        public String to;

        @JsonProperty("longueur")
        public int length;

        @JsonProperty("couleur")
        public Color color;
    }

    public static Board loadFromResource(String resourcePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream inputStream =
                     BoardLoader.class.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IOException("File not found: " + resourcePath);
            }

            BoardJson data = mapper.readValue(inputStream, BoardJson.class);
            Board board = new Board();

            for (Place place : data.places) {
                board.addPlace(place);
            }

            for (LineJson lineData : data.lines) {
                Place departure = board.getPlace(lineData.from);
                Place arrival = board.getPlace(lineData.to);

                if (departure == null || arrival == null) {
                    throw new IllegalArgumentException(
                            "Unknown place on line " + lineData.id);
                }

                board.addLine(new Line(
                        lineData.id,
                        departure,
                        arrival,
                        lineData.length,
                        lineData.color
                ));
            }

            return board;
        }
    }
}
