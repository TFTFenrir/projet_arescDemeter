package game_util.tile.terrestre;

import game_util.resource.*;

/**
 * class to represent a pasture tile
 */
public class Pasture extends Terrestrial {

    /**
     * constructor of the class
     */
    public Pasture(Resource resource,String name){
        super(new Sheep(),"Pasture");
    }
    
}
