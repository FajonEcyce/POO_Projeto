package objects;


import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameObject{

    public Bomb(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }

    public boolean isBoom() {
        return true ;
    }

    
    
}
