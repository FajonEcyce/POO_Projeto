package objects;

import java.util.List;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Projetil extends GameObject {

    public Projetil(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }
    
    public void project(Direction direction, List<GameObject> objects) {
        Point2D position = getPosition();
        position = position.plus(direction.asVector());
        super.setPosition(position);
    }

    public boolean isProjetil() {
        return true;
    }
    
}
