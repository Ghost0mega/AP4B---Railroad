package fr.utbm.ap4b.game;

import java.util.List;
import fr.utbm.ap4b.piece.*;
import fr.utbm.ap4b.board.*;

public class Player {
	//Attributes:
	private int id;
	private static int nextId = 0;
	private String username;
	private List<ObjectiveCard> objectiveCards;
	private List<TrainCard> trainCards;
	private int amountOfTrains;
	
	//Constructors:
	Player() {
		this.id = nextId++;
		this.username = "Player" + this.id;
		this.objectiveCards = null;
		this.trainCards = null;
		this.amountOfTrains = 0;
	}
	
	//Methods:
	public int getId() { return this.id; }
	public void setUsername(String username) { this.username = username; }
	public String getUsername() { return this.username; }
	public List<ObjectiveCard> getObjectiveCards() { return this.objectiveCards; }
	public List<TrainCard> getTrainCards() { return this.trainCards; }
	public int getAmountOfTrains() { return this.amountOfTrains; }
	public void setAmountOfTrains(int amountOfTrains) { this.amountOfTrains = amountOfTrains; }
	public void addTrainCard(TrainCard trainCard) { this.trainCards.add(trainCard); }
	public void addObjectiveCard(ObjectiveCard objectiveCard) { this.objectiveCards.add(objectiveCard); }

}
