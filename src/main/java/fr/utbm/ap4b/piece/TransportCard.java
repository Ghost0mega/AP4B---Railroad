package fr.utbm.ap4b.piece;

import fr.utbm.ap4b.game.Color;

public class TransportCard extends Card {
	//Attributes:
	private Color type;
	
	//Constructors:
	TransportCard() {
		this.type = Color.NEUTRAL;
	}
	
	//Methods:
	public void setType(Color type) { this.type = type; }
	public Color getType() { return this.type; }
}
