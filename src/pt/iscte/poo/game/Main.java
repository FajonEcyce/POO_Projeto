package pt.iscte.poo.game;

import pt.iscte.poo.gui.ImageGUI;

public class Main {
	
	public static void main(String[] args) {
		ImageGUI gui = ImageGUI.getInstance();
		GameEngine engine = new GameEngine(0);
		RoomManager.getInstance().initialize(engine);
		gui.setStatusMessage("Good luck!");
		gui.registerObserver(engine);
		gui.go();
	}	
	
}
