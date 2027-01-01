package fr.utbm.ap4b.board;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Place {
    private final int x;
    private final int y;
    private final String id;
    private final String name;

    @JsonCreator
    public Place(@JsonProperty("id") String id,
                 @JsonProperty("nom") String name,
                 @JsonProperty("x") int x,
                 @JsonProperty("y") int y) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
}
