package fr.utbm.ap4b.board;

public class Place {
    private String id;
    private String name;
    private int x;
    private int y;

    public Place() {}

    public Place(String id, String name, int x, int y) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}
