package application;

class Player{
	String name ,team;
	int runs,wickets;
	
	public Player(String name ,String team,int runs,int wickets) {
		this.name=name;
		this.team=team;
		this.runs=runs;
		this.wickets=wickets;
	}
	public String getName() {
		return name;	
	}
	public String getTeam() {
		return team;	
	}
	public int getRuns() {
		return runs;	
	}
	public int getWickets() {
		return wickets;	
	}
	public void displayPlayer() {
		System.out.println("Player : "+name+"Team : "+team+"Runs : "+runs+"Wickets : "+wickets);
	}
}

public class IPLConsoleApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
