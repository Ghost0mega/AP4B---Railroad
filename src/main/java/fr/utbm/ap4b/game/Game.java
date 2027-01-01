package fr.utbm.ap4b.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import fr.utbm.ap4b.board.Board;
import fr.utbm.ap4b.board.Line;
import fr.utbm.ap4b.board.Place;
import fr.utbm.ap4b.piece.ObjectiveCard;
import fr.utbm.ap4b.piece.TransportCard;

public class Game {
    //Attributs:
    private boolean isLastTurn;
    private boolean isFinished;
    private int currentPlayerIndex;
    private int lastPlayerid;
    private Board board;
    private List<Player> players;
    private List<TransportCard> transportDeck;
    private List<TransportCard> transportDiscardPile;
    private List<ObjectiveCard> objectiveDeck;

    //Constructeurs:
    public Game() {
        this.players = new ArrayList<>();
        this.transportDeck = new ArrayList<>();
        this.transportDiscardPile = new ArrayList<>();
        this.objectiveDeck = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.isFinished = false;
    }

    //Méthodes:
    public Board getBoard() {
        return board;
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public int getTransportDeckSize() {
        return transportDeck.size();
    }

    public int getTransportDiscardSize() {
        return transportDiscardPile.size();
    }

    public int getObjectiveDeckSize() {
        return objectiveDeck.size();
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setFinished(boolean finished) {
        this.isFinished = finished;
    }

    public boolean checkFinished() {
        //TODO
        return false;
    }

    public void initGame(
            Board board,
            List<Player> players,
            List<TransportCard> initialTransportCards,
            List<ObjectiveCard> initialObjectiveCards,
            int startingTransportsPerPlayer,
            int startingTransportCardsPerPlayer) {
        if (players == null || players.size() < 2) {
            throw new IllegalArgumentException("Il faut au moins 2 joueurs pour démarrer une partie.");
        }

        this.board = board;
        this.players = new ArrayList<>(players);
        this.currentPlayerIndex = 0;
        this.isFinished = false;

        this.transportDeck = new ArrayList<>(initialTransportCards);
        this.transportDiscardPile = new ArrayList<>();
        this.objectiveDeck = new ArrayList<>(initialObjectiveCards);

        Collections.shuffle(this.transportDeck);
        Collections.shuffle(this.objectiveDeck);

        for (Player player : this.players) {
            player.setAmountOfPieces(startingTransportsPerPlayer);
            for (int i = 0; i < startingTransportCardsPerPlayer; i++) {
                TransportCard drawn = drawTransportCard();
                if (drawn != null) {
                    player.addTransportCard(drawn);
                }
            }
        }
    }

    public Player getCurrentPlayer() {
        if (players.isEmpty()) {
            return null;
        }
        return players.get(currentPlayerIndex);
    }

    public void nextTurn() {
        if (!players.isEmpty()) {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }
    }

    public boolean checkLastTurn() {
        //TODO
        return false;
    }

    public TransportCard drawTransportCard() {
        if (transportDeck.isEmpty()) {
            if (transportDiscardPile.isEmpty()) {
                return null;
            }
            transportDeck.addAll(transportDiscardPile);
            transportDiscardPile.clear();
            Collections.shuffle(transportDeck);
        }
        return transportDeck.remove(transportDeck.size() - 1);
    }

    public ObjectiveCard drawObjectiveCard() {
        if (objectiveDeck.isEmpty()) {
            return null;
        }
        return objectiveDeck.remove(objectiveDeck.size() - 1);
    }

    public void discardTransportCards(List<TransportCard> cards) {
        if (cards != null && !cards.isEmpty()) {
            transportDiscardPile.addAll(cards);
        }
    }

    public boolean claimLine(Player player, Line line, Color chosenColor) {
        if (isFinished || player == null || line == null) {
            return false;
        }
        if (!player.equals(getCurrentPlayer())) {
            return false;
        }
        if (!line.isFree()) {
            return false;
        }
        if (!player.canAffordTransport(line)) {
            return false;
        }

        List<TransportCard> spentCards = player.payTransport(line, chosenColor);
        discardTransportCards(spentCards);

        line.claim(player);
        nextTurn();
        return true;
    }

    public boolean isLineFree(Line line) { return line.isFree(); }

    public void markLine(Line line, Player player) {
        //TODO
    }

    public void playerDrawTransportCard(Player player) {
        if (player != null) {
            for (int i = 0; i < 2; i++) {
                TransportCard card = drawTransportCard();
                if (card != null) {
                    player.addTransportCard(card);
                }
            }
        }
        nextTurn();
    }

    public void playerDrawObjectiveCard(Player player) {
        if (player != null) {
            ObjectiveCard card = drawObjectiveCard();
            if (card != null) {
                player.addObjectiveCard(card);
            }
        }
        nextTurn();
    }

    public void buildStation(Place location) {
        //TODO
    }

    public void checkBackInGame() {
        throw new UnsupportedOperationException();
        //TODO
    }

    public List<TransportCard> revealTransportCards(int amount) {
        throw new UnsupportedOperationException();
        //TODO
    }

    private void refillDeck() {
        //TODO
        throw new UnsupportedOperationException();
    }
}