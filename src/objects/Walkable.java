package objects;

import pt.iscte.poo.utils.Point2D;

public class Walkable extends GameObject {

    public Walkable(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }
    
    public boolean isWalkable(){
        return true;
    }
    
}
