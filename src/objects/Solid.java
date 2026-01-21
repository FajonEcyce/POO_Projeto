package objects;

import pt.iscte.poo.utils.Point2D;

public class Solid extends GameObject {
    Solid(String name , Point2D position , int layer){
        super(name , position , layer) ;
    }

    public boolean isSolid(){
        return true;
    }

    
}
