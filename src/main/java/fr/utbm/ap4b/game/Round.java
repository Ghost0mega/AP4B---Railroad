package fr.utbm.ap4b.game;

import java.util.List;

import fr.utbm.ap4b.board.Line;
import fr.utbm.ap4b.board.Place;
import fr.utbm.ap4b.piece.ObjectiveCard;
import fr.utbm.ap4b.piece.TransportCard;

//TODO
public class Round {
    //Attributs:
    Player currentPlayer;
    private Game game;

    //Constructeur:
    public Round() {

    }

    public Round(Player currentPlayer, Game game) {
        this.currentPlayer = currentPlayer;
        this.game = game;
    }

    //Méthodes:
    public void setGame(Game game) { this.game = game; }
    public Game getGame() { return this.game; }
    public void setCurrentPlayer(Player currentPlayer) { this.currentPlayer = currentPlayer; }
    public Player getCuPlayer() { return this.currentPlayer; }

    public boolean canBuild(Line line, List<TransportCard> cards) {
        throw new UnsupportedOperationException();
    }

    public void build(Place place, List<TransportCard> cards) {
        throw new UnsupportedOperationException();
    }

    public boolean checkBuild() {
        throw new UnsupportedOperationException();
    }

    public boolean checkCards(List<TransportCard> supplementCards, Color color) {
        throw new UnsupportedOperationException();
    }

    public Player getCurrentPlayer() {
        throw new UnsupportedOperationException();
    }

    public TransportCard drawTransportCard() {
        throw new UnsupportedOperationException();
    }

    public ObjectiveCard drawObjectiveCard() {
        throw new UnsupportedOperationException();
    }

    public void discardTransportCards(List<TransportCard> cards) {
        throw new UnsupportedOperationException();
    }

    public boolean claimLine(Player player, Line line) {
        throw new UnsupportedOperationException();
    }

    public boolean claimTunnel(Player player, Line tunnel) {
        throw new UnsupportedOperationException();
    }

    public void playerDrawTransportCard(int index) {
        throw new UnsupportedOperationException();
    }

    public void playerDrawObjectiveCard(int amount) {
        throw new UnsupportedOperationException();
    }

    public void validateChoice(List<TransportCard> keeped, List<TransportCard> rejected) {
        throw new UnsupportedOperationException();
    }

    public boolean validateCardsTunnel(Line tunnel, List<TransportCard> cards) {
        throw new UnsupportedOperationException();
    }

    public void putBack(List<TransportCard> rejected) {
        throw new UnsupportedOperationException();
    }

    public int computeSupplement(List<TransportCard> cards, Color color) {
        throw new UnsupportedOperationException();
    }

    private boolean validateDiscards() {
        throw new UnsupportedOperationException();
    }
}
