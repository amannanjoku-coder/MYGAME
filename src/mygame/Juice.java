package mygame;
public class Juice extends Item {
	private boolean drinks;
	
	public Juice() {
		super("juice");
		drinks = false;
	}
	@Override
	public void read() {
		if (drinks) {
			Game.print("You read the " + getName() + ", nothing valuable is in here.");
		}
		else {
			Game.inventory.add(new Item("password"));
			drinks = true;
			Game.print("You read the " + getName() + "and find the password.");
		}
	}

}