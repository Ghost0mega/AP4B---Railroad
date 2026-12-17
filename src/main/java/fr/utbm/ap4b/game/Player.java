package fr.utbm.ap4b.game;

public class Player {
	//Attributes:
	private int id;
	private static int nextId = 0;
	private int points;
	private String username;
	
	//Constructors:
	public Player() {
		this.id = nextId++;
		this.username = "Player" + this.id;
	}
	
	//Methods:
	public int getId() { return this.id; }
	public void setUsername(String username) { this.username = username; }
	public String getUsername() { return this.username; }
}
