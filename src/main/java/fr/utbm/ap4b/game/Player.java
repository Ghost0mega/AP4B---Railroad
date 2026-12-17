package fr.utbm.ap4b.game;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import fr.utbm.ap4b.piece.*;
import fr.utbm.ap4b.board.*;

public class Player {
	//Attributes:
	private int id;
	private static int nextId = 0;
	private int points;
	private String username;
	private ArrayList<ObjectiveCard> objectiveCards;
	private ArrayList<TrainCard> trainCards;
	private int amountOfTrains;
	
	//Constructors:
	public Player() {
		this.id = nextId++;
		this.username = "Player" + this.id;
		this.objectiveCards = new ArrayList<ObjectiveCard>();
		this.trainCards = new ArrayList<TrainCard>();
		this.amountOfTrains = 0;
	}

	public Player(String username) {
		this();
		if (username != null && !username.isBlank()) {
			this.username = username;
		}
	}
	
	//Methods:
	public int getId() { return this.id; }
	public void setUsername(String username) { this.username = username; }
	public String getUsername() { return this.username; }
	public ArrayList<ObjectiveCard> getObjectiveCards() { return this.objectiveCards; }
	public ArrayList<TrainCard> getTrainCards() { return this.trainCards; }
	public int getAmountOfTrains() { return this.amountOfTrains; }
	public void setAmountOfTrains(int amountOfTrains) { this.amountOfTrains = amountOfTrains; }

	public void addTrainCard(TrainCard trainCard) { this.trainCards.add(trainCard); }
	public void removeTrainCard(TrainCard trainCard) { this.trainCards.remove(trainCard); }
	
	public void addObjectiveCard(ObjectiveCard objectiveCard) { this.objectiveCards.add(objectiveCard); }
	public void removeObjectiveCard(ObjectiveCard objectiveCard) { this.objectiveCards.remove(objectiveCard); }

	public int countTrainCards(Color color) {
		int n = 0;
		for (TrainCard trainCard : this.trainCards) {
			if (trainCard.getType() == color) {
				n++;
			}
		}
		return n;
	}

	public boolean canAffordTrainRide(Line line) {
		if (this.amountOfTrains < line.getLength()) {
			return false;
		}

		if (line.getColor() == Color.NEUTRE) {
			for (Color color : Color.values()) {
				if (color != Color.NEUTRE && countTrainCards(color) >= line.getLength()) {
					return true;
				}
			}
			return false;
		}

		return countTrainCards(line.getColor()) >= line.getLength();
	}

	public List<TrainCard> payTrainRide(Line line, Color chosenColor) {
		int needed = line.getLength();
		Color effectiveColor = (line.getColor() == Color.NEUTRE) ? chosenColor : line.getColor();

		if (effectiveColor == null || effectiveColor == Color.NEUTRE) {
			throw new IllegalArgumentException("Couleur invalide pour la ligne " + line);
		}
		if (line.getColor() != Color.NEUTRE && chosenColor != null && chosenColor != line.getColor()) {
			throw new IllegalArgumentException("La couleur choisie ne correspond pas à la ligne");
		}
		if (this.amountOfTrains < needed || countTrainCards(effectiveColor) < needed) {
			throw new IllegalStateException("Le joueur ne peut pas payer cette ligne");
		}

		List<TrainCard> discarded = new ArrayList<>();
		Iterator<TrainCard> it = this.trainCards.iterator();
		while (it.hasNext() && discarded.size() < needed) {
			TrainCard card = it.next();
			if (card.getType() == effectiveColor) {
				discarded.add(card);
				it.remove();
			}
		}

		this.amountOfTrains -= needed;
		return discarded;
	}

	@Override
	public String toString() {
		return this.username + " (id=" + this.id + ", trains=" + this.amountOfTrains
				+ ", cartes=" + this.trainCards.size() + ", objectifs=" + this.objectiveCards.size() + ")";
	}
}