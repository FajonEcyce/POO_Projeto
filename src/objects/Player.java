package objects;

import pt.iscte.poo.utils.Point2D;

public class Player extends Character {

	public Player(int layer, Point2D position){
		super("JumpMan" , position, layer) ;
		this.setEnd(true) ;
		this.setDoor(true) ;
		this.setHealth(200) ;
		this.setAttack(15) ;
	}

	public boolean isPlayer() {
		return true ;
	}

}
