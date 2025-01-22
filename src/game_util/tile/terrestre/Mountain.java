package game_util.tile.terrestre;
<<<<<<< HEAD
import   
=======
import game_util.*;
import game_util.resource.Ore;
import game_util.resource.Resource;
>>>>>>> 596b91db2f7727b4add9226814769394a2392f43

/**
 * class to represent a mountain tile
 */
<<<<<<< HEAD
public class Mountain {
    
public Mountain(){
    super(ore); 
}   
=======
public class Mountain extends Terrestrial{

    public Mountain(){
        super(); 
        Ore ore = new Ore();
        this.resource = ore;
    }

    public void displayTile() {
        System.out.println("Mo");
    }

>>>>>>> 596b91db2f7727b4add9226814769394a2392f43
}
