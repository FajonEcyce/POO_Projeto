package objects;

import pt.iscte.poo.utils.Point2D;

public class Box extends Character{

    public Box(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }
    
    public boolean isBox() {
        return true ;
    }
}
