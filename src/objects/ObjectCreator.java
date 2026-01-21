package objects;

import pt.iscte.poo.utils.Point2D;  

public class ObjectCreator{
    
        public static GameObject createObject(Point2D position, char c){
            switch (c) {
                case 'W':
                    return new Solid("Wall" , position , 1) ; 
                case 'S': 
                    return new Climable("Stairs" , position , 0) ;
                case 's': 
                    return new Attack("Sword" , position , 1 , 15) ;
                case 't' :
                    return new Trap("Trap" , position , 1) ;
                case '0' :
                    return new Door("DoorClosed" , position , 1) ;
                case 'P' :
                    return new End("Princess" , position , 1) ;
                case 'm' :
                    return new Life("GoodMeat" , position , 1 , 50);
                case ' ' :
                    return new Walkable("Floor" , position , 0) ;
                case 'G' :
                    return new DK("DonkeyKong" , position , 1) ;
                case 'B' :
                    return new BombItem("Bomb" , position , 1) ;
                case 'b' :
                	return new Enemy("Bat" , position , 1) ;
                case 'T' :
                	return new Thief("Thief" , position , 1) ;
                default:
                    return new Walkable("Floor" , position , 0) ;        
            }
        }

        public static GameObject createObject2(Point2D position){
            return new Projetil("Banana" , position , 2) ;
        }

        public static GameObject createObject3(Point2D position){
            return new Bomb("Bomb" , position , 1) ;
        }

        public static GameObject createObject4(Point2D position){
            return new Fire("Fire" , position , 0) ;
        }
}
