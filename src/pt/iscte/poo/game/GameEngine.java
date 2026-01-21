package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import objects.GameObject;
import objects.Walkable;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {
	
	private Room currentRoom;
	private int lastTickProcessed = 0;
	private List<GameObject> objects = new ArrayList<>();
	private int currentRoomIndex;
	private int bombTick ;
	private long tempoInicio ;
	private long tempoFim ;
	
	public GameEngine(int currentRoomIndex) {
		tempoInicio = System.currentTimeMillis() ;
		ImageGUI.getInstance().update();
		File file = getFiles()[currentRoomIndex];
		currentRoom = new Room(file, currentRoomIndex);
		objects = currentRoom.getObjects();
		for(GameObject o : objects) {
			ImageGUI.getInstance().addImage(new Walkable("Floor" , o.getPosition() , 0)) ;
			ImageGUI.getInstance().addImage(o);
		}
	}
	
	public File[] getFiles() {
		File dir = new File("rooms");
		return dir.listFiles();
	}
	
	public List<GameObject> getObjects() {
		return objects;
	}
	public void nextRoom() {
		List<GameObject> objToRemove = new ArrayList<>();
		ImageGUI.getInstance().clearImages();
			for(GameObject o2 : objects){
				if(!(o2.isPlayer()))
				objToRemove.add(o2);
			}
		objects.removeAll(objToRemove);
		currentRoomIndex++;
		File file = getFiles()[currentRoomIndex];
		currentRoom = new Room(file, currentRoomIndex);
		objects = currentRoom.getObjects();
		for(GameObject o : objects) {
			ImageGUI.getInstance().addImage(new Walkable("Floor" , o.getPosition() , 0)) ;
			ImageGUI.getInstance().addImage(o);
		}
    	ImageGUI.getInstance().setStatusMessage("Next Room!");
	}

	public void lostLife() {
		List<GameObject> objToRemove = new ArrayList<>();
		ImageGUI.getInstance().clearImages();
			for(GameObject o2 : objects){
				if(!(o2.isPlayer()))
				objToRemove.add(o2);
			}
		objects.removeAll(objToRemove);
		File file = getFiles()[currentRoomIndex];
		currentRoom = new Room(file, currentRoomIndex);
		objects = currentRoom.getObjects();
		for(GameObject o : objects) {
			ImageGUI.getInstance().addImage(new Walkable("Floor" , o.getPosition() , 0)) ;
			ImageGUI.getInstance().addImage(o);
		}
    	ImageGUI.getInstance().setStatusMessage("Lost onde Life!");
	}
	
	public void winGame() {
		tempoFim = System.currentTimeMillis() ;
		long tempoTotal = (tempoFim - tempoInicio) / 1000 ;
		Highscores.savePlayerScore((int) tempoTotal) ;
		
	}
	
	@Override
	public void update(Observed source) {
		if (ImageGUI.getInstance().wasKeyPressed()) {
			int k = ImageGUI.getInstance().keyPressed();
			System.out.println("Keypressed " + k);
			if (Direction.isDirection(k)) {
				System.out.println("Direction! ");
				currentRoom.moveManel(Direction.directionFor(k));
			}
			if(k == KeyEvent.VK_B && currentRoom.getManel().getBomb()) {
				currentRoom.placeBomb();
				bombTick = lastTickProcessed ;
			}
		}
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) {
			processTick();
		}
		ImageGUI.getInstance().update();
	}

	private void processTick() {
		System.out.println("Tic Tac : " + lastTickProcessed);
		if(lastTickProcessed % 2 == 0) {
			currentRoom.addBanana();
		}
		if (lastTickProcessed == bombTick + 5) {
			currentRoom.explodeBomb() ;
		}
		currentRoom.update();
		lastTickProcessed++;
		
	}



}
