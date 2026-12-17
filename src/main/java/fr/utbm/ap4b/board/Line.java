package fr.utbm.ap4b.board;

import fr.utbm.ap4b.game.Color;

public class Line {
    private final String id;
    private final Place departure;
    private final Place arrival;
    private final int length;
    private final Color color;
    private int ownerId;

    public Line(String id, Place departure, Place arrival, int length, Color color) {
        this.id = id;
        this.departure = departure;
        this.arrival = arrival;
        this.length = length;
        this.color = color;
        this.ownerId = -1;
    }

    public String getId() { return id; }
    public Place getDeparture() { return departure; }
    public Place getArrival() { return arrival; }
    public int getLength() { return length; }
    public Color getColor() { return color; }
    public int getOwnerId() { return ownerId; }

    public boolean isFree() {
        return ownerId == -1;
    }

    public void claim(int playerId) {
        if (!isFree()) {
            throw new IllegalStateException("Line " + id + " is already claimed.");
        }
        this.ownerId = playerId;
    }

    @Override
    public String toString() {
        String status = isFree() ? "Free" : "Claimed by " + ownerId;
        return id + " : " + departure.getName() + " <-> " + arrival.getName()
                + " [length=" + length + ", color=" + color + ", " + status + "]";
    }
}
