package fr.utbm.ap4b.board;

import fr.utbm.ap4b.game.Couleur;

public class Ligne {
    private final String id;
    private final Lieu depart;
    private final Lieu arrivee;
    private final int longueur;
    private final Couleur couleur;
    private String proprietaireId; // null tant que la ligne est libre

    public Ligne(String id, Lieu depart, Lieu arrivee, int longueur, Couleur couleur) {
        this.id = id;
        this.depart = depart;
        this.arrivee = arrivee;
        this.longueur = longueur;
        this.couleur = couleur;
        this.proprietaireId = null;
    }

    public String getId() { return id; }
    public Lieu getDepart() { return depart; }
    public Lieu getArrivee() { return arrivee; }
    public int getLongueur() { return longueur; }
    public Couleur getCouleur() { return couleur; }
    public String getProprietaireId() { return proprietaireId; }

    public boolean estLibre() {
        return proprietaireId == null;
    }

    public void occuper(String joueurId) {
        if (!estLibre()) {
            throw new IllegalStateException("La ligne " + id + " est déjà occupée.");
        }
        this.proprietaireId = joueurId;
    }

    @Override
    public String toString() {
        String etat = estLibre() ? "Libre" : "Prise par " + proprietaireId;
        return id + " : " + depart.getNom() + " <-> " + arrivee.getNom()
                + " [longueur=" + longueur + ", couleur=" + couleur + ", " + etat + "]";
    }
}