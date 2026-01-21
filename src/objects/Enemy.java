package objects;

import java.util.List;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Enemy extends Character {

    public Enemy(String name , Point2D position , int layer) {
        super(name , position , layer) ;
    }
    
    public boolean isEnemy() {
        return true;
    }
   
    public void move(List<GameObject> objects, int roomIndex, Player manel) {
        int random = (int) (Math.random() * (roomIndex + 1));
        Direction direction = Direction.random();
        while ( direction.equals(Direction.UP) || direction.equals(Direction.DOWN) )
            direction = Direction.random();
        if(random == 0)
            super.move(direction, objects);
        else{
            if(getPosition().isLeft(getPosition(), manel.getPosition()))
                super.move(Direction.LEFT, objects);
            if (getPosition().isRight(getPosition(), manel.getPosition()))
                super.move(Direction.RIGHT, objects);
        }
        for (GameObject o : objects) {
            if (o.isPlayer() && o.getPosition().equals(manel.getPosition())) {
                batalha(manel.getPosition(), manel.getAttack(), manel.getHealth(), objects);
            }
        }
    }
}
