package fr.utbm.ap4b.piece;

import fr.utbm.ap4b.game.*;

public class TrainCard extends Card {
	//Attributes:
	private Couleur type;
	
	//Constructors:
	TrainCard() {
		this.type = Couleur.NEUTRE;
	}
	
	//Methods:
	public void setType(Couleur type) { this.type = type; }
	public Couleur getType() { return this.type; }
}
