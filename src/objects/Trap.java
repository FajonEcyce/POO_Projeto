package objects;

import pt.iscte.poo.utils.Point2D;

public class Trap extends Solid {
    public Trap(String name , Point2D position , int layer){
        super(name , position , layer) ;
    }    

    public boolean isTrap(){
        return true;
    }
}
