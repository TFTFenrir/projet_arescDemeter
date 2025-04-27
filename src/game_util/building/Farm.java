package game_util.building;

import java.util.List;

import game_util.*;
import game_util.resource.Ore;
import game_util.resource.Wood;
import game_util.tile.Tile;
import game_util.tile.aquatique.*;

/**
 * class that represent a farm
 */
public class Farm extends Building {
    
    public static final int nbMinToBuildFarmOre = 1;
    public static final int nbMinToBuildFarmWood = 1;
    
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
        return player.hasResource(new Ore(), nbMinToBuildFarmOre) &&
               player.hasResource(new Wood(), nbMinToBuildFarmWood);
    }

    /**
     * verify if the player has a port or a building on the island
     * @param board the board of the game
     * @param player the player who wants to build the camp
     * @return boolean if the player has two buildings on every islands
     */
    public boolean canBuildFarmOnIsland(Board board, Player player, Position pos){
        List<List<Position>> islands = board.getIslands();
        for (List<Position> island : islands){
            if (island.contains(pos)){
                boolean playerOwnsIsland = false;
                for (Position position : island){
                    Tile tile = board.getTile(position);
                    if (tile.getOwner() == player){
                        playerOwnsIsland = true;
                        break;
                    }
                }
                if (playerOwnsIsland){
                    return true;
                }
            }
        }
        return player.hasBuilding(new Port());
    }

}

