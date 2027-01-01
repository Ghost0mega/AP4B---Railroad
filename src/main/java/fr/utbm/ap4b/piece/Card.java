package fr.utbm.ap4b.piece;

abstract class Card {
	//Attributes:
	private int id;
	private static int nextId = 0;
	
	//Constructors:
	Card() {
		this.id = nextId++;
	}
	
	//Methods:
	public int getId() { return this.id; }
}
