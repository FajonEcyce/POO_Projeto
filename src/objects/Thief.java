package objects;

import pt.iscte.poo.utils.Point2D;

public class Thief extends Enemy{

    public Thief(String name, Point2D position, int layer) {
        super(name, position, layer);
    }
    
    public boolean isThief() {
        return true;
    }


}
