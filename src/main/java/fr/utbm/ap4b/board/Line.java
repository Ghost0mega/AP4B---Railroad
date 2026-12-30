package fr.utbm.ap4b.board;

import fr.utbm.ap4b.game.Color;
import fr.utbm.ap4b.game.Player;

public class Line {
    private final int length;
    private final String id;
    private final Color color;
    private final Place departure;
    private final Place arrival;
    private Player owner;

    public Line(String id, Place departure, Place arrival, int length, Color color) {
        this.id = id;
        this.departure = departure;
        this.arrival = arrival;
        this.length = length;
        this.color = color;
        this.owner = null;
    }

    public String getId() { return id; }
    public Place getDeparture() { return departure; }
    public Place getArrival() { return arrival; }
    public int getLength() { return length; }
    public Color getColor() { return color; }
    public Player getOwner() { return owner; }

    public boolean isFree() {
        return owner == null;
    }

    public void claim(Player player) {
        if (!isFree()) {
            throw new IllegalStateException("Line " + id + " is already claimed.");
        }
        this.owner = player;
    }

    @Override
    public String toString() {
        String status = isFree() ? "Free" : "Claimed by " + owner.getUsername();
        return id + " : " + departure.getName() + " <-> " + arrival.getName()
                + " [length=" + length + ", color=" + color + ", " + status + "]";
    }
}