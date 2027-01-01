package fr.utbm.ap4b.game;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import fr.utbm.ap4b.piece.*;
import fr.utbm.ap4b.board.*;

public class Player {
	//Attributes:
    private int id;
	private static int nextId;
	private int points;
    private int pieces;
	private int amountOfPieces;
    private String username;
    private List<ObjectiveCard> objectiveCards;
    private List<TransportCard> transportCards;
	
	//Constructors:
	public Player() {
		this.id = nextId++;
		this.username = "Player" + this.id;
		this.objectiveCards = new ArrayList<ObjectiveCard>();
		this.transportCards = new ArrayList<TransportCard>();
		this.amountOfPieces = 0;
	}

	public Player(String username) {
		this();
		if (username != null && !username.isBlank()) {
			this.username = username;
		}
	}
	
	//Methods:
	public int getId() { return this.id; }
	public void setPoints(int amount) { this.points = amount; }
	public void addPoints(int amount) { this.points += amount; }
	public int getPoints() { return this.points; }
	public void setPieces(int amount) { this.pieces = amount; }
	public void removePieces(int amount) { this.pieces -= amount; }
	public int getPieces() {return this.pieces; }
	public void setUsername(String username) { this.username = username; }
	public String getUsername() { return this.username; }
	public List<ObjectiveCard> getObjectiveCards() { return this.objectiveCards; }
	public List<TransportCard> gettransportCards() { return this.transportCards; }
	public int getAmountOfPieces() { return this.amountOfPieces; }
	public void setAmountOfPieces(int amountOfPieces) { this.amountOfPieces = amountOfPieces; }

	public void addTransportCard(TransportCard TransportCard) { this.transportCards.add(TransportCard); }
	public void addTransportCards(List<TransportCard> cards) { this.transportCards.addAll(cards); }
	public void removeTransportCard(TransportCard TransportCard) { this.transportCards.remove(TransportCard); }
	
	public void addObjectiveCard(ObjectiveCard objectiveCard) { this.objectiveCards.add(objectiveCard); }
	public void addObjectiveCards(List<ObjectiveCard> cards) { this.objectiveCards.addAll(cards); }
	public void removeObjectiveCard(ObjectiveCard objectiveCard) { this.objectiveCards.remove(objectiveCard); }

	public int countTransportCards(Color color) {
		int n = 0;
		for (TransportCard TransportCard : this.transportCards) {
			if (TransportCard.getType() == color) {
				n++;
			}
		}
		return n;
	}

	public boolean canAffordTransport(Line line) {
		if (this.amountOfPieces < line.getLength()) {
			return false;
		}

		if (line.getColor() == Color.NEUTRAL) {
			for (Color color : Color.values()) {
				if (color != Color.NEUTRAL && countTransportCards(color) >= line.getLength()) {
					return true;
				}
			}
			return false;
		}

		return countTransportCards(line.getColor()) >= line.getLength();
	}

	public List<TransportCard> payTransport(Line line, Color chosenColor) {
		int needed = line.getLength();
		Color effectiveColor = (line.getColor() == Color.NEUTRAL) ? chosenColor : line.getColor();

		if (effectiveColor == null || effectiveColor == Color.NEUTRAL) {
			throw new IllegalArgumentException("Couleur invalide pour la ligne " + line);
		}
		if (line.getColor() != Color.NEUTRAL && chosenColor != null && chosenColor != line.getColor()) {
			throw new IllegalArgumentException("La couleur choisie ne correspond pas à la ligne");
		}
		if (this.amountOfPieces < needed || countTransportCards(effectiveColor) < needed) {
			throw new IllegalStateException("Le joueur ne peut pas payer cette ligne");
		}

		List<TransportCard> discarded = new ArrayList<>();
		Iterator<TransportCard> it = this.transportCards.iterator();
		while (it.hasNext() && discarded.size() < needed) {
			TransportCard card = it.next();
			if (card.getType() == effectiveColor) {
				discarded.add(card);
				it.remove();
			}
		}

		this.amountOfPieces -= needed;
		return discarded;
	}

	public List<Station> getOwnedStations() {
		return null;
		//TODO
	}

	@Override
	public String toString() {
		return this.username + " (id=" + this.id + ", trains=" + this.amountOfPieces
				+ ", cartes=" + this.transportCards.size() + ", objectifs=" + this.objectiveCards.size() + ")";
	}
}