package game_util.tile.terrestre;

import game_util.resource.*;

/**
 * class to represent a field tile
 */
public class Field extends Terrestrial {
    
    /**
     * constructor of the class
     */
    public Field(){
        super(new Wheat(),"Field");
    }

}
