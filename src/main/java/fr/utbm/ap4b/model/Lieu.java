package fr.utbm.ap4b.model;

public class Lieu {
    private String id;
    private String nom;
    private int x;
    private int y;

    public Lieu() {}

    public Lieu(String id, String nom, int x, int y) {
        this.id = id;
        this.nom = nom;
        this.x = x;
        this.y = y;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public String toString() {
        return nom + " (" + id + ")";
    }
}