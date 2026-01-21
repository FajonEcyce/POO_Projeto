package objects;

import pt.iscte.poo.utils.Point2D;

public class Fire extends GameObject{
    
    public Fire(String name, Point2D position, int id) {
        super(name, position, id);
    }    

    public boolean isFire() {
        return true;
    }
}
