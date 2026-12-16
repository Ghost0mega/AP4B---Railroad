package fr.utbm.ap4b.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import fr.utbm.ap4b.board.*;
import fr.utbm.ap4b.piece.*;

public class Game {
    private Board board;
    private List<Player> players;
    private int currentPlayerIndex;

    private List<TrainCard> trainDeck;
    private List<TrainCard> trainDiscardPile;
    private List<ObjectiveCard> objectiveDeck;

    private boolean finished;

    public Game() {
        this.players = new ArrayList<>();
        this.trainDeck = new ArrayList<>();
        this.trainDiscardPile = new ArrayList<>();
        this.objectiveDeck = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.finished = false;
    }

    public void initGame(
            Board board,
            List<Player> players,
            List<TrainCard> initialTrainCards,
            List<ObjectiveCard> initialObjectiveCards,
            int startingTrainsPerPlayer,
            int startingTrainCardsPerPlayer) {
        if (players == null || players.size() < 2) {
            throw new IllegalArgumentException("Il faut au moins 2 joueurs pour démarrer une partie.");
        }

        this.board = board;
        this.players = new ArrayList<>(players);
        this.currentPlayerIndex = 0;
        this.finished = false;

        this.trainDeck = new ArrayList<>(initialTrainCards);
        this.trainDiscardPile = new ArrayList<>();
        this.objectiveDeck = new ArrayList<>(initialObjectiveCards);

        Collections.shuffle(this.trainDeck);
        Collections.shuffle(this.objectiveDeck);

        for (Player player : this.players) {
            player.setAmountOfTrains(startingTrainsPerPlayer);
            for (int i = 0; i < startingTrainCardsPerPlayer; i++) {
                TrainCard drawn = drawTrainCard();
                if (drawn != null) {
                    player.addTrainCard(drawn);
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

    public TrainCard drawTrainCard() {
        if (trainDeck.isEmpty()) {
            if (trainDiscardPile.isEmpty()) {
                return null;
            }
            trainDeck.addAll(trainDiscardPile);
            trainDiscardPile.clear();
            Collections.shuffle(trainDeck);
        }
        return trainDeck.remove(trainDeck.size() - 1);
    }

    public ObjectiveCard drawObjectiveCard() {
        if (objectiveDeck.isEmpty()) {
            return null;
        }
        return objectiveDeck.remove(objectiveDeck.size() - 1);
    }

    public void discardTrainCards(List<TrainCard> cards) {
        if (cards != null && !cards.isEmpty()) {
            trainDiscardPile.addAll(cards);
        }
    }

    public boolean claimLine(Player player, Line line, Color chosenColor) {
        if (finished || player == null || line == null) {
            return false;
        }
        if (!player.equals(getCurrentPlayer())) {
            return false;
        }
        if (!line.isFree()) {
            return false;
        }
        if (!player.canAffordTrainRide(line)) {
            return false;
        }

        List<TrainCard> spentCards = player.payTrainRide(line, chosenColor);
        discardTrainCards(spentCards);

        line.claim(player.getId());
        nextTurn();
        return true;
    }

    public void playerDrawTrainCard(Player player) {
        if (player != null) {
            for (int i = 0; i < 2; i++) {
                TrainCard card = drawTrainCard();
                if (card != null) {
                    player.addTrainCard(card);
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

    // Getters utiles
    public Board getBoard() {
        return board;
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public int getTrainDeckSize() {
        return trainDeck.size();
    }

    public int getTrainDiscardSize() {
        return trainDiscardPile.size();
    }

    public int getObjectiveDeckSize() {
        return objectiveDeck.size();
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }
}