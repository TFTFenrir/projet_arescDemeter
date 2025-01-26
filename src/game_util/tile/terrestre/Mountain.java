package game_util.tile.terrestre;

import game_util.resource.*;

/**
 * class to represent a mountain tile
 */
public class Mountain extends Terrestrial{

    public Mountain(Resource resource,String name){
        super(new Ore(),"Mountain");
    }
}
