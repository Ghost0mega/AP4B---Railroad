package fr.utbm.ap4b.piece;

import fr.utbm.ap4b.board.Lieu;

public class ObjectiveCard extends Card {
	//Attributes:
	private Lieu start;
	private Lieu end;
	private int points;
	
	//Constructors:
	ObjectiveCard() {
	}
	
	//Methods:
	public void setStart(Lieu start) { this.start = start; }
	public Lieu getStart() { return this.start; }
	public void setEnd(Lieu end) { this.end = end; }
	public Lieu getEnd() { return this.end; }
	public void setPoints(int points) { this.points = points; }
	public int getPoints() {return this.points; }
}
