package objects;

import pt.iscte.poo.utils.Point2D;

public class BombItem extends Item {
	
    public BombItem(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }
    
    public boolean isBomb() {
        return true ;
    }

    
}
