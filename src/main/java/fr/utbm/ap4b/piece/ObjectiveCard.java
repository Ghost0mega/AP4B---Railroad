package fr.utbm.ap4b.piece;

import fr.utbm.ap4b.board.Place;

public class ObjectiveCard extends Card {
	//Attributes:
	private boolean completed;
    private int points;
    private Place start;
    private Place end;
	
	//Constructors:
	ObjectiveCard() {
	}
	
	//Methods:
	public void setStart(Place start) { this.start = start; }
	public Place getStart() { return this.start; }
	public void setEnd(Place end) { this.end = end; }
	public Place getEnd() { return this.end; }
	public void setPoints(int points) { this.points = points; }
	public int getPoints() {return this.points; }
	public void setCompleted(boolean completed) { this.completed = completed; }
	public boolean getCompleted() { return this.completed; }
}
