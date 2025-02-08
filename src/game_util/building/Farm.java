package game_util.building;

import game_util.*;
import game_util.tile.terrestre.Terrestrial;

/**
 * class that represent a farm
 */
public class Farm extends Building {

    /**
     * The constructor of the class Farm
     */
    public Farm() {
        super(1, 1, "Farm");
    }
    
    /**
     * evolute the farm to an exploitation
     */
    public void evolveToExploitation(){
        this.size = 2;
        this.multiplicatorResource = 2;
        this.name = "Exploitation";
    }

    /**
     * verify if a Building can be buiding at the position give in parameter
     * @param board the board
     * @param pos the position
     */
    public boolean canBuildAt(Board board, Position pos){
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null);
    }

}
