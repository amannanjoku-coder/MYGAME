package mygame;

public class MgWorld {

	public static void main(String[] args) {
		Game.loadDescription("Room Descriptions.txt");
		Room currentRoom = buildWorld();
		System.out.println(currentRoom); 
		currentRoom = currentRoom.getExit(0); 
		System.out.println(currentRoom); 
		currentRoom = currentRoom.getExit(3); 
		System.out.println(currentRoom); 
		currentRoom = currentRoom.getExit(2); 
		System.out.println(currentRoom); 
		currentRoom = currentRoom.getExit(1); 
		System.out.println(currentRoom);
		currentRoom = currentRoom.getExit(2); 
		System.out.println(currentRoom); 
		currentRoom = currentRoom.getExit(4); 
		System.out.println(currentRoom); 		
	}
	
	public static Room buildWorld() {
		Item keycard = new Item("SchoolID");
		Item flyer = new Item("Involvement flyer");
		Item bookbag = new Item("Bookbag");
		Item drink = new Item("Drink");
		Item food = new Item("Cafeteria Food");
		Item lbook = new Item("Library Book");
		Item mfridge = new Item("Mini Fridge", true);
		
		Room dormRoom = new Room("Dorm Room");// "Personal Living space on campus.",bookbag);
		Room library = new Room("Library"); //, "Go study and get work done.", keycard);
		Room meeting = new Room("Club Meeting"); //, "Be ready and involved for your organization meeting.", flyer);
		Room classroom = new Room("Classroom"); //, "Get to class on time and ready to learn.");
		Room cafe = new Room("Cafeteria");//, "Go eat, get energy up, and socialize.", food);
		Room party = new Room("Party");//, "You decide to party for the night, but at a cost.", drink);
		
		dormRoom.addExit(party, 3);
		dormRoom.addExit(library, 0);
		dormRoom.addExit(cafe, 1);
		dormRoom.addItem(bookbag);
		dormRoom.addItem(keycard);
		dormRoom.addItem(mfridge);
		
		library.addExit(dormRoom, 0);
		library.addItem(lbook);
		
		party.addExit(dormRoom,  3);
		party.addExit(meeting, 4);
		party.addItem(drink);
		
		meeting.addItem(flyer);
		meeting.addExit(cafe, 4);
		
		cafe.addItem(food);
		cafe.addExit(meeting, 5);
		cafe.addExit(classroom, 3);
		cafe.addExit(dormRoom, 0);
		
		classroom.addExit(cafe, 2);
		return dormRoom;
		
	}
}