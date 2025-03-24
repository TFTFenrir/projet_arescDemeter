package game_util.tile.aquatique;

import game_util.tile.*;
import game_util.resource.*;

/**
 * class to represent an aquatic tile
 */
public class Aquatique extends Tile {
    
    /**
     * constructor of the class
     * @param resource the resource of the tile
     * @param name the name of the resource
     */
    public Aquatique(Resource resource, String name){
        super(resource, name);
    }

    /**
     * harvest the resources on the tile
     */
    // public void harvest(){
    //     this.owner.addResource(this.resource, 1);
    // }
    
}
