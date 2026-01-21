package objects;

import pt.iscte.poo.utils.Point2D;

public class Climable extends GameObject {
    
    public Climable(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }   

    public boolean isClimable() {
        return true;
    }
}
