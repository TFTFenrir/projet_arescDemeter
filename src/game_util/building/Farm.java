package game_util.building;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.Terrestrial;
import java.util.Map;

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

        /**
     * verify if the player can build a farm with his resources
     * @param player the player who want to build the exploitation
     * @return boolean if the player can build the farm
     */
    public boolean canBuild(Player player) {
        Map<Resource, Integer> resources = player.getAllResources();
        Wood wood = new Wood();
        Ore ore = new Ore();
        if (resources.containsKey(ore) && resources.containsKey(wood) && resources.get(ore) >= 1 && resources.get(wood) >= 1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean buildFarm(Player player, Board board, Position pos){
        if (this.canBuild(player) && this.canBuildAt(board, pos)){
            player.removeResource(new Wood(), multiplicatorResource);
            player.removeResource(new Ore(), multiplicatorResource);
            board.setBuilding(pos, this);
            return true;
        }
        return false;
    }
}
