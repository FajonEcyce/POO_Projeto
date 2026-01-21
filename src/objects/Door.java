package objects;

import pt.iscte.poo.utils.Point2D;

public class Door extends GameObject {
    
    public Door(String name , Point2D position , int layer){
        super(name , position , layer) ;
    }

    public boolean isDoor(){
        return true;
    }
}
