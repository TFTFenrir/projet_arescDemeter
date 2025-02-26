package game_util.building;

import java.util.HashMap;
import java.util.Map;

import game_util.*;
import game_util.resource.Resource;
import game_util.tile.aquatique.*;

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
        return (!(board.getTile(pos) instanceof Sea) && board.getTile(pos).getOwner() == null);
    }

        /**
     * verify if the player can build a farm with his resources
     * @param player the player who want to build the exploitation
     * @return boolean if the player can build the farm
     */
    public boolean canBuild(Player player) {
        Map<Resource, Integer> resources = player.getAllResources();
        Resource ore = new Resource("Ore");
        Resource wood = new Resource("Wood");
        return resources.containsKey(ore) && resources.get(ore) >= 1 
            && resources.containsKey(wood) && resources.get(wood) >= 1;
    }

}