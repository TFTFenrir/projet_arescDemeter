package game_util.tile.terrestre;

import game_util.resource.*;
import game_util.tile.*;

/**
 * class to represent a terrestrial tile
 */
public class Terrestrial extends Tile{

    /**
     * constructor of the class
     * @param name the name of the resource
     */
    public Terrestrial(Resource resource, String name){
        super(resource, name);
    }

    /**
     * harvest the resources on the tile
     */
    public void harvest(){
        if (this.owner != null){
            this.owner.addResource(this.resource, 1);
        }
    }

}
