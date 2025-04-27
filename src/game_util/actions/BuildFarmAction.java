package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.Tile;
import game_util.tile.aquatique.Sea;
import java.util.InputMismatchException;
import java.util.Scanner;
import game_util.tile.terrestre.*;

/**
 * action to build a farm
 */
public class BuildFarmAction implements Actions {


    public static final int nbMinOreToBuildFarm = 1;
    public static final int nbMinWoodToBuildFarm = 1;
    /**
     * verify if the player can build a farm with his resources and at the specified position
     * @param board the board of the game
     * @param pos the position where the player wants to build the farm
     * @param player the player who wants to build the farm
     * @return boolean if the farm can be built
     */
    public boolean canBeExecuted(Player player, Board board) {
        return player.hasResource(new Ore(), nbMinOreToBuildFarm) && 
               player.hasResource(new Wood(), nbMinWoodToBuildFarm);
    }

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        Farm farm = new Farm();
        return (board.getTile(pos) instanceof Terrestrial && board.getTile(pos).getOwner() == null && farm.canBuildFarmOnIsland(board, player, pos));
    }

    public void execute(Board board, Player player, Position pos) {
        Farm farm = new Farm();
    
        if (!canBeExecuted(player, board)) {
            // En production tu peux logger, ou lever une exception personnalisée si tu veux.
            System.out.println("Vous n'avez pas les ressources nécessaires pour construire une ferme.");
            return;
        }
    
        Tile tile = board.getTile(pos);
        tile.setBuilding(farm);
        tile.setOwner(player);
        
        player.removeResource(new Wood(), 1);
        player.removeResource(new Ore(), 1);
        player.addBuilding(farm, 1);
    }
    

    /**
     * display the action
     */
    public String toString() {
        return ("Construire une ferme (1 Wood, 1 Ore)");
    }
}
