package game_util.tile.terrestre;

import game_util.resource.*;

/**
 * class to represent a field tile
 */
public abstract class Field extends Terrestrial {
    
    public Field(Resource resource,String name){
        super(new Wheat(),"Field");
    }

}
