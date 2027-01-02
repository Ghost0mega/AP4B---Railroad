package fr.utbm.ap4b.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import fr.utbm.ap4b.board.Board;
import fr.utbm.ap4b.board.Line;
import fr.utbm.ap4b.piece.ObjectiveCard;
import fr.utbm.ap4b.piece.Station;
import fr.utbm.ap4b.piece.TransportCard;

public class Player {
    // Attributs
    private final int id;
    private static int nextId = 0;
    private int points;
    private int amountOfPieces;
    private String username;
    private final List<ObjectiveCard> objectiveCards;
    private final List<TransportCard> transportCards;
    private final List<Station> ownedStations;

    // Constructeurs
    public Player() {
        this.id = nextId++;
        this.username = "Player" + this.id;
        this.points = 0;
        this.amountOfPieces = 0;
        this.objectiveCards = new ArrayList<>();
        this.transportCards = new ArrayList<>();
        this.ownedStations = new ArrayList<>();
    }

    public Player(String username) {
        this();
        if (username != null && !username.isBlank()) {
            this.username = username.trim();
        }
    }

    // Identité & score
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username != null && !username.isBlank()) {
            this.username = username.trim();
        }
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void addPoints(int amount) {
        this.points += amount;
    }

    // Pions (source unique)
    public int getAmountOfPieces() {
        return amountOfPieces;
    }

    public void setAmountOfPieces(int amountOfPieces) {
        if (amountOfPieces < 0) {
            throw new IllegalArgumentException("Le nombre de pions ne peut pas être négatif.");
        }
        this.amountOfPieces = amountOfPieces;
    }

    public void removePieces(int amount) {
        if (amount < 0 || amount > this.amountOfPieces) {
            throw new IllegalArgumentException("Retrait de pions invalide : " + amount);
        }
        this.amountOfPieces -= amount;
    }

    // Cartes Transport
    public List<TransportCard> getTransportCards() {
        return transportCards;
    }

    public void addTransportCard(TransportCard card) {
        if (card != null) {
            transportCards.add(card);
        }
    }

    public void addTransportCards(List<TransportCard> cards) {
        if (cards != null) {
            for (TransportCard card : cards) {
                addTransportCard(card);
            }
        }
    }

    public void removeTransportCard(TransportCard card) {
        transportCards.remove(card);
    }

    public int countTransportCards(Color color) {
        if (color == null) {
            return 0;
        }
        int count = 0;
        for (TransportCard card : transportCards) {
            if (card.getType() == color) {
                count++;
            }
        }
        return count;
    }

    // Cartes Objectif
    public List<ObjectiveCard> getObjectiveCards() {
        return objectiveCards;
    }

    public void addObjectiveCard(ObjectiveCard card) {
        if (card != null) {
            objectiveCards.add(card);
        }
    }

    public void addObjectiveCards(List<ObjectiveCard> cards) {
        if (cards != null) {
            for (ObjectiveCard card : cards) {
                addObjectiveCard(card);
            }
        }
    }

    public void removeObjectiveCard(ObjectiveCard card) {
        objectiveCards.remove(card);
    }

    // Gares
    public List<Station> getOwnedStations() {
        return Collections.unmodifiableList(ownedStations);
    }

    public void addStation(Station station) {
        if (station != null && !ownedStations.contains(station)) {
            station.setOwner(this);
            ownedStations.add(station);
        }
    }

    // Logique de prise de ligne
    public boolean canAffordTransport(Line line) {
        if (line == null || amountOfPieces < line.getLength()) {
            return false;
        }

        int needed = line.getLength();
        int neutralCount = countTransportCards(Color.NEUTRAL);

        if (line.getColor() == Color.NEUTRAL) {
            for (Color color : Color.values()) {
                if (color != Color.NEUTRAL && countTransportCards(color) + neutralCount >= needed) {
                    return true;
                }
            }
            return false;
        }

        return countTransportCards(line.getColor()) + neutralCount >= needed;
    }

    public List<TransportCard> payTransport(Line line, Color chosenColor) {
        Objects.requireNonNull(line, "La ligne ne peut pas être nulle.");
        int needed = line.getLength();
        Color effectiveColor = (line.getColor() == Color.NEUTRAL) ? chosenColor : line.getColor();

        if (effectiveColor == null || effectiveColor == Color.NEUTRAL) {
            throw new IllegalArgumentException("Couleur invalide pour la ligne " + line);
        }
        if (line.getColor() != Color.NEUTRAL && chosenColor != null && chosenColor != line.getColor()) {
            throw new IllegalArgumentException("La couleur choisie ne correspond pas à la ligne");
        }
        if (!canAffordTransport(line)) {
            throw new IllegalStateException("Le joueur ne peut pas payer cette ligne");
        }

        List<TransportCard> discarded = new ArrayList<>();
        Iterator<TransportCard> it = transportCards.iterator();

        // 1. Utiliser d'abord les cartes de la couleur demandée
        while (it.hasNext() && discarded.size() < needed) {
            TransportCard card = it.next();
            if (card.getType() == effectiveColor) {
                discarded.add(card);
                it.remove();
            }
        }

        // 2. Compléter avec des cartes NEUTRAL si besoin
        if (discarded.size() < needed) {
            it = transportCards.iterator();
            while (it.hasNext() && discarded.size() < needed) {
                TransportCard card = it.next();
                if (card.getType() == Color.NEUTRAL) {
                    discarded.add(card);
                    it.remove();
                }
            }
        }

        if (discarded.size() < needed) {
            // Rollback minimal si jamais l'état était incohérent
            transportCards.addAll(discarded);
            throw new IllegalStateException("Pas assez de cartes pour payer la ligne");
        }

        amountOfPieces -= needed;
        return discarded;
    }

    public List<Line> getClaimedLines(Board board) {
        if (board == null) {
            return List.of();
        }
        return board.getLines().stream()
                .filter(line -> this.equals(line.getOwner()))
                .toList();
    }

    @Override
    public String toString() {
        return username + " (id=" + id + ", points=" + points + ", trains=" + amountOfPieces
                + ", cartes=" + transportCards.size() + ", objectifs=" + objectiveCards.size() + ")";
    }
}