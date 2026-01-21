package objects;

import pt.iscte.poo.utils.Point2D;

public class DK extends Enemy {

    public DK(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }

    public boolean isDK() {
        return true;
    }
    
}
