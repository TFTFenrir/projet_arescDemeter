package game_util.tile.terrestre;

import game_util.resource.*;

/**
 * class to represent a forest tile
 */
public class Forest extends Terrestrial{

    public Forest(){
        super(new Wood(),"Forest");
    }

}