package fr.utbm.ap4b.piece;

import fr.utbm.ap4b.game.*;

public class TrainCard extends Card {
	//Attributes:
	private Color type;
	
	//Constructors:
	TrainCard() {
		this.type = Color.NEUTRE;
	}
	
	//Methods:
	public void setType(Color type) { this.type = type; }
	public Color getType() { return this.type; }
}
