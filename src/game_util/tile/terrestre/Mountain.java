package game_util.tile.terrestre;
import game_util.*;
import game_util.resource.Ore;
import game_util.resource.Resource;

/**
 * class to represent a mountain tile
 */
public class Mountain extends Terrestrial{

    public Mountain(){
        super(); 
        Ore ore = new Ore();
        this.resource = ore;
    }

    public void displayTile() {
        System.out.println("Mo");
    }

}
