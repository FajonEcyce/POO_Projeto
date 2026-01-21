package pt.iscte.poo.game;

import objects.*;
import pt.iscte.poo.gui.ImageGUI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import pt.iscte.poo.utils.*;
import java.io.File;
import java.io.FileNotFoundException;

public class Room {

	private Player manel;
	private List<GameObject> objects = new ArrayList<>();
	private int roomIndex;

	public void update() {
		fallManel();
		for (GameObject o : objects) {
	        if (o.isEnemy() && !o.isDK()) {
	            fallBat((Enemy) o);
	        }
	    }
		moveBanana();
		moveDK();
		if(manel.getHealth() == 0) {
			manel.lose();
		}
		updateFire();
	}
	
	public Room(File file, int roomIndex) {
		this.roomIndex = roomIndex;
		try {
			Scanner scanner = new Scanner(file);    
			int y = 0;
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				if (line.startsWith("#"))
					continue;
				for (int x = 0; x < line.length(); x++) {
					Point2D point = new Point2D(x, y);
					char token = line.charAt(x);
					if(token == 'H') {
						manel = new Player(1, point);
						ImageGUI.getInstance().addImage(manel);
					}
					objects.add(ObjectCreator.createObject(point, token));
				}
				y++;
			}
			
			scanner.close();
		} catch (FileNotFoundException e) {
			System.err.println("Arquivo não encontrado: " + e.getMessage());
		}
	}

	public void moveBanana() {
		for (GameObject o : objects) {
			if(o.isProjetil()){
				Projetil p = (Projetil) o;
				p.project(Direction.DOWN, objects);
			}
			if (o.isPlayer() && o.getPosition().equals(getManel().getPosition())) {
				getManel().takeLife();
			}
		}
	}

	public void addBanana() {
		List<GameObject> toAdd = new ArrayList<>();
		for (GameObject o : objects) {
			if(o.isDK()) {
				toAdd.add(ObjectCreator.createObject2(o.getPosition()));
			}
		}
		objects.addAll(toAdd);
		ImageGUI.getInstance().addImages(toAdd);
	}

	public void moveManel(Direction direction) {
		manel.move(direction, objects);
	}
	
	public void fallManel() {
		boolean shouldFall = false;
		Point2D positionBelow = getManel().getPosition().plus(Direction.DOWN.asVector());
		for (GameObject o : objects) {
			if (o.getPosition().equals(positionBelow)) { 
				if (o.isWalkable()) {
					shouldFall = true;
				}
				break;
			}
		}
		if (shouldFall) {
			getManel().move(Direction.DOWN , objects);
		}
	}
	
	public void fallBat(Enemy bat) {
	    boolean shouldFall = false;
	    Point2D positionBelow = bat.getPosition().plus(Direction.DOWN.asVector());
	    for (GameObject o : objects) {
	        if (o.getPosition().equals(positionBelow)) {
	            if (o.isClimable()) {
	                shouldFall = true;
	            }
	            break;
	        }
	    }
	    if (shouldFall) {
	        bat.move(Direction.DOWN, objects);
	    }
		else
			bat.move(objects, roomIndex, manel);
	}

	
	public void moveDK() {
		for (GameObject o : objects) {
			if (o.isDK()) {
				DK dk = (DK) o;
				dk.move(objects, roomIndex, manel);
			}
		}
	}
	
	public Player getManel() {
		return manel;
	}
	
	public List<GameObject> getObjects() {
		return objects;
	}

	public void explode(Point2D position, List<GameObject> objects) {
        List<GameObject> toRemove = new ArrayList<>();
        for ( GameObject o : objects ) {
            if(o.isPickable() && o.getPosition().equals(position)) {
            	toRemove.add(o); 
            }
            if(o.isClimable() && o.getPosition().equals(position)) {
        		toRemove.add(o);
            }
			if(o.isBoom() && o.getPosition().equals(position)) {
				toRemove.add(o);
			}
        }
        objects.removeAll(toRemove);
        ImageGUI.getInstance().removeImages(toRemove);
    }

	public void placeBomb() {
		manel.placeBomb(objects);
		
	}
	
	public void explodeBomb() {
		
	    List<GameObject> toRemove = new ArrayList<>() ;
	    List<GameObject> toAdd = new ArrayList<>();

	    for (GameObject o : objects) {
	    	
	        if (o.isBoom()) {
	            toRemove.add(o);
	            ImageGUI.getInstance().removeImage(o);
	            
	            Point2D bombPosition = o.getPosition();
	            List<Point2D> pointsInRange = bombPosition.getWideNeighbourhoodPoints();
	            
	            for (Point2D point : pointsInRange) {
	            	
	                for (GameObject obj : objects) {
	                	
	                    toAdd.add(ObjectCreator.createObject4(point));
						toAdd.add(ObjectCreator.createObject4(o.getPosition()));
						ImageGUI.getInstance().addImage(ObjectCreator.createObject4(point));
						ImageGUI.getInstance().addImage(ObjectCreator.createObject4(o.getPosition()));

	                    if (obj.getPosition().equals(point) && !( (obj.isSolid() && !obj.isTrap()) || obj.isClimable()) ) {
	                        toRemove.add(obj);
	                        ImageGUI.getInstance().removeImage(obj);
	                    }
	                    
	                    if (o.getPosition().equals(manel.getPosition()) || manel.getPosition().equals(point)) {
	                    	manel.lose();
	                    }

	                    if (o.isEnemy() && o.getPosition().equals(point)) {	
	                        toRemove.add(obj);
	                        ImageGUI.getInstance().removeImage(obj);
	                    }
	                    
	                }
	                
	            }
	            
	        }
	        
	    } 
	    
		objects.addAll(toAdd);
	    objects.removeAll(toRemove);
	    
	}
	
	public void updateFire() {
		List<GameObject> toRemove = new ArrayList<>();
		for (GameObject o : objects) {
			if (o.isFire()) {
				toRemove.add(o);
				ImageGUI.getInstance().removeImage(o);
			}
		}
		objects.removeAll(toRemove);
	}
	
	
}