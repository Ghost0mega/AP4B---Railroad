package fr.utbm.ap4b.piece;

import fr.utbm.ap4b.board.Place;
import fr.utbm.ap4b.game.Player;

public class Station {

    //Attributs:
    private int id;
    private static int nextId;
    private Player owner;
    private Place location;

    //Constructeur:
    public Station() {
        this.id = ++this.nextId;
    }

    //Méthodes:
    public int getId() { return this.id; }
    public void setOwner(Player player) { this.owner = player; }
    public Player getowner() { return this.owner; }
    public void setLocation(Place location) { this.location = location; }
    public Place getLocation() { return this.location; }
}
