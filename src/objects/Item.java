package objects;

import pt.iscte.poo.utils.Point2D;

public class Item extends GameObject {

    public Item(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }

    public boolean isPickable() {
        return true;
    }
    
   
}
