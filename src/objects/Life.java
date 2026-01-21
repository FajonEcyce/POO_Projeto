package objects;
import pt.iscte.poo.utils.Point2D;

public class Life extends Item {
	
    private int life;

    public Life(String name , Point2D position , int layer , int life) {
        super(name , position , layer) ;
        this.life = life ;
    }
    
    public int getLifeValue() {
        return life;
    }
    
    public boolean isLife() {
        return true;
    }
    
}
