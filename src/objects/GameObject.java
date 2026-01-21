package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile {
	
	private String name ;
	private Point2D position ;
	private int layer ;
	private int health ;
	private int attack ;

    public GameObject (String name , Point2D position , int layer){
        this.name = name ;
        this.position = position ;
        this.layer = layer ;
    }

    public void setPosition(Point2D position){
        this.position = position ;
    }

    public int getHealth(){
        return health ;
    }
    
    public int getAttack(){
        return attack ;
    }

    public boolean isProjetil(){
        return false ;
    }
    
    public boolean isClimable(){
        return false ;
    }

    public boolean isSolid(){
        return false ;
    }

    public boolean isWalkable(){
        return false ;
    }

    public boolean isPickable(){
        return false ;
    }

    public boolean isAttack(){
        return false ;
    }

    public boolean isLife(){
        return false;
    }

    public boolean isDoor(){
        return false;
    }

    public boolean isPlayer(){
        return false;    
    }	

    public boolean isEnd(){
        return false;
    }

    public boolean isEnemy(){
        return false;
    }

    public boolean isTrap(){
        return false;
    }

    public boolean isBomb(){
        return false;
    }

    public boolean isBoom(){
        return false;
    }
    
    public boolean isDK() {
    	return false ;
    }

    public boolean isFire() {
    	return false ;
    }
    
    public boolean isBox() {
    	return false ;
    }

    public boolean isThief() {
    	return false ;
    }

    @Override
	public String getName() {
		return name ;
	}
    
    @Override
	public Point2D getPosition() {
		return position ;
	}

	@Override
	public int getLayer() {
		return layer ;
	}

}
