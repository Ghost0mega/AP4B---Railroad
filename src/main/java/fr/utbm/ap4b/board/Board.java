package fr.utbm.ap4b.board;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Board {
    private final Map<String, Place> places = new LinkedHashMap<>();
    private final List<Line> lines = new ArrayList<>();

    public void addPlace(Place place) {
        places.put(place.getId(), place);
    }

    public void addLine(Line line) {
        lines.add(line);
    }

    public Place getPlace(String id) {
        return places.get(id);
    }

    public List<Place> getPlaces() {
        return List.copyOf(places.values());
    }

    public List<Line> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public List<Line> getUnclaimedLines() {
        return lines.stream().filter(Line::isFree).toList();
    }
}
