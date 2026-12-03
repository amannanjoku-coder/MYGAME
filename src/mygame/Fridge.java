package mygame;

public class Fridge extends Item {
	private boolean opened;
	private boolean notebooks;
	
	public Fridge() {
		super("safe", true);
		opened = false;
		notebooks = false;
	}
	@Override
	public void open() {
		if(opened) {
			Game.print("The safe has already been opened.");
		} else {
			opened = true;
	}  if (!notebooks) {
			Game.getCurrentRoom().addItem(new Juicebox());
			notebooks = true;
		Game.print("You open the " + getName()  +  " and find some juice and some food.");
	}
	}
	
	@Override
	public void close() {
			if (opened) {
				opened = false;
				Game.print("You close the fridge.");
		}
		else {
			Game.print("The safe is fridge already boi.");
		}
		
	}
}
