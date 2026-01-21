package objects;

import pt.iscte.poo.utils.Point2D;

public class End extends GameObject {

    public End(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }

    public boolean isEnd() {
        return true ;
    }

}
