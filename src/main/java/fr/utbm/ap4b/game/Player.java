package fr.utbm.ap4b.game;

import java.util.ArrayList;

import fr.utbm.ap4b.piece.*;
import fr.utbm.ap4b.board.*;

public class Player {
	//Attributes:
	private int id;
	private static int nextId = 0;
	private String username;
	private ArrayList<ObjectiveCard> objectiveCards;
	private ArrayList<TrainCard> trainCards;
	private int amountOfTrains;
	
	//Constructors:
	Player() {
		this.id = nextId++;
		this.username = "Player" + this.id;
		this.objectiveCards = new ArrayList<ObjectiveCard>();
		this.trainCards = new ArrayList<TrainCard>();
		this.amountOfTrains = 0;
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

	private int countTrainCards(Color color) {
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

}
