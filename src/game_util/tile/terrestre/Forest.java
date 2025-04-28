package game_util.tile.terrestre;

import game_util.resource.*;

/**
 * class to represent a forest tile
 */
public class Forest extends Terrestrial{

    /**
     * constructor of the class
     */
    public Forest(){
        super(new Wood(),"Forest");
    }

}