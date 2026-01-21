package objects;

import pt.iscte.poo.utils.Point2D;

public class Attack extends Item{
    private int attack;

    public Attack(String name , Point2D position , int layer , int attack) {
        super(name , position , layer) ;
        this.attack = attack ;
    }

    public int getAttackValue() {
        return attack;
    }

    public boolean isAttack() {
        return true;
    }
    
}
