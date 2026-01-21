package objects;

import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.Highscores;
import pt.iscte.poo.game.RoomManager;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Time;

public class Character extends GameObject{
	
	private boolean isEnd = false ;
	private boolean isDoor = false ;
	private int attack = 0 ;
	private int health = 0 ;
    private int doorIndex = 0 ;
    private int control = 0 ;
	private boolean bomb = false ;

    public Character(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }
    
    public void setEnd(boolean isEnd) {
    	 this.isEnd = isEnd ;
    }
    
    public void setDoor(boolean isDoor) {
    	this.isDoor = isDoor ;
    }
    
    public void setHealth(int health) {
    	this.health = health ;
    }
    
    public void setAttack(int attack) {
    	this.attack = attack ;
    }
    
    public int getAttack() {
    	return attack ;
    }

    public void move(Direction direction, List<GameObject> objects) {
		Point2D position = getPosition();
		Point2D posAfterMove = position.plus(direction.asVector());
		boolean canMove = false;
		if(isInside(posAfterMove) && !isWall(posAfterMove, objects)){
			canMove = true;
			if(direction.equals(Direction.UP) && !canClimb(position, objects, direction))
				canMove = false;
			if(isItem(posAfterMove, objects) && isPlayer())
				pickItem(posAfterMove, objects);
			if(isDoor(posAfterMove, objects)) {
				doorIndex++;
				control = doorIndex + 1;
			}
			if(isEnd(posAfterMove, objects)) {
				win();
			}
			if(isTrap(posAfterMove, objects) || isProjetil(position, objects)) {
				takeLife();
			}
			if( ( isCharacter(posAfterMove, objects) && !isThief(posAfterMove, objects) ) && isPlayer() ) {
				batalha(posAfterMove, 15, 100, objects);
			}
			if(isThief(posAfterMove, objects) && isPlayer()){
				steal(position, objects);
			}
		}
		if(canMove) {
			super.setPosition(posAfterMove);
		}
		if(control == doorIndex + 1) {
			RoomManager.getInstance().nextRoom();
		}
	}

	public boolean isInside( Point2D position) {
		if(position.getX() >= 10 || position.getX() < 0 || position.getY() >= 9 || position.getY() < 0) 
			return false;
		else
			return true;
	}	

	public boolean isWall(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if (o.isSolid() && o.getPosition().equals(position))
				b = true;
		}
		return b;
	}

	public boolean isItem(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if (o.isPickable() && o.getPosition().equals(position))
				b = true;
		}
		return b;
	}

	public void pickItem(Point2D position, List<GameObject> objects) {
		List<GameObject> toRemove = new ArrayList<>();
		for (GameObject o : objects) {
			if(o.getPosition().equals(position) && o.isPickable()) {
				if(o.isAttack()){
					Attack attackItem = (Attack) o;
					attack += attackItem.getAttackValue();
					ImageGUI.getInstance().setStatusMessage("Player Attack is now: " + attack);
				}
				if(o.isLife()){
					Life lifeItem = (Life) o;
					health += lifeItem.getLifeValue();
					ImageGUI.getInstance().setStatusMessage("Player Life is now: " + health);
				}
				if(o.isBomb()){
					bomb = true;
				}
			toRemove.add(o);
			ImageGUI.getInstance().removeImage(o);
			}
		}
		objects.removeAll(toRemove);
	}

	public boolean canClimb(Point2D position, List<GameObject> objects, Direction direction) {
		boolean b = false;
		for (GameObject o : objects) {
			if (o.isClimable() && o.getPosition().equals(position))
				b = true;
		}
		return b;
	}

	public boolean isDoor(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if(o.isDoor() && o.getPosition().equals(position) && isDoor == true) {
				b = true;
			}
		}
		return b;
	}

	public boolean isEnd(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if(o.isEnd() && o.getPosition().equals(position)&& isEnd == true){
				b = true;
			}
		}
		return b;
	}

	public boolean isTrap(Point2D position, List<GameObject> objects) {
		boolean b = false;
		Point2D positionBelow = position.plus(Direction.DOWN.asVector());
		for (GameObject o : objects) {
			if(o.isTrap() && (o.getPosition().equals(positionBelow) || o.getPosition().equals(position.plus(Direction.RIGHT.asVector())) || o.getPosition().equals(position.plus(Direction.LEFT.asVector())))){
				b = true;
			}
		}
		return b;
	}

	public boolean isProjetil(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if(o.isProjetil() && o.getPosition().equals(position)){
				b = true;
			}
		}
		return b;
	}
	public boolean isCharacter(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if((o.isEnemy() || o.isPlayer()) && o.getPosition().equals(position)){
				b = true;
			}
		}
		return b;
	}

	public boolean isBox(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if(o.isBox() && o.getPosition().equals(position)){
				b = true;
			}
		}
		return b;
	}

	public void moveBox(Point2D position, List<GameObject> objects, Direction direction) {
		for (GameObject o : objects) {
			if(o.isBox() && o.getPosition().equals(position)){
				Character c = (Character) o;
				c.move(direction, objects);
			}
	}
		
	}

	public boolean getBomb() {
		return bomb;
	}

	public void win() {
		ImageGUI.getInstance().showMessage("Parabéns!", "Você ganhou!");
		String mensagem = "Melhores Tempos: \n" ;
		RoomManager.getInstance().getGameEngine().winGame() ;
		for (Integer score : Highscores.getHighestScores()) {
			mensagem += Time.convertToTime(score).toString() + "\n" ;
		}
		ImageGUI.getInstance().showMessage("Highscores!", mensagem);
		ImageGUI.getInstance().clearImages();
		System.exit(0);
	}

	public void lose() {
		ImageGUI.getInstance().showMessage("Game Over", "Você Perdeu!");
		ImageGUI.getInstance().clearImages();
		System.exit(0);
	}

    public int getDoorIndex() {
		return doorIndex;
	}

	public void takeLife() {
		health -= 10;
		ImageGUI.getInstance().setStatusMessage("Player Life is now: " + health);
	}
	
    public void batalha(Point2D position, int enemyAttack, int enemyLife, List<GameObject> objects) {
		List<GameObject> toRemove = new ArrayList<>();
		while(enemyLife > 0 && health > 0){
			enemyLife -= attack;
			health -= enemyAttack;
		}
		if(enemyLife <= 0){
			for(GameObject o : objects){
				if(o.isEnemy() && o.getPosition().equals(position)){
					toRemove.add(o);
					break;
				}
			}
			objects.removeAll(toRemove);
			ImageGUI.getInstance().removeImages(toRemove);
			ImageGUI.getInstance().setStatusMessage("Player Life is now: " + health);
		}
		if(health <= 0){
		    lose();
		}
	}

	public void placeBomb( List<GameObject> objects ) {
		if( bomb ){
			GameObject Bomb = ObjectCreator.createObject3(getPosition());
			objects.add(Bomb);
			ImageGUI.getInstance().addImage(Bomb);
		}

	}

	public int getHealth() {
		return health;
	}

	public void steal(Point2D position, List<GameObject> objects) {
		int random = (int) (Math.random() * 2 );
		if(bomb == false && attack > 15){
			attack = 15;
			ImageGUI.getInstance().setStatusMessage("attack has been stoolen: " + attack);
		}
		else if( bomb == true && attack == 15){
			bomb = false;
			ImageGUI.getInstance().setStatusMessage("bomb has been stoolen");
		}
		else if( bomb == true && attack > 15){
			if(random == 0){
				bomb = false;
				ImageGUI.getInstance().setStatusMessage("bomb has been stoolen");
			}
			else{
				attack = 15;
				ImageGUI.getInstance().setStatusMessage("attack has been stoolen: " + attack);
			}
		}
	}

	public boolean isThief(Point2D position, List<GameObject> objects) {
		boolean b = false;
		for (GameObject o : objects) {
			if(o.isThief() && o.getPosition().equals(position)){
				b = true;
			}
		}
		return b;
	}
}
