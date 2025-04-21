package game_util.actions;

import game_util.*;
import game_util.building.Port;
import game_util.resource.*;
import game_util.tile.terrestre.Terrestrial;
import java.util.Map;

/**
 * action to build a port
 */
public class BuildPortAction implements Actions {

    public static final int nbMinSheepToBuildPort = 2;
    public static final int nbMinWoodToBuildPort = 1;

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasEnoughWood = false;
        boolean hasEnoughSheep = false ;
        for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
            if (entry.getKey() instanceof Wood){
                hasEnoughWood = entry.getValue() >= nbMinWoodToBuildPort;
            }
            if (entry.getKey() instanceof Sheep){
                hasEnoughSheep = entry.getValue() >= nbMinSheepToBuildPort;
            }
        }
        return hasEnoughWood && hasEnoughSheep;
    }

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        Port port = new Port();
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null) && 
               port.isAquaticTileNextTo(board, pos) && 
               port.canBuildPortOnIsland(board, player);
    }

    /**
     * build a port
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        Port port = new Port();
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {
            player.removeResource(new Sheep(), 2);
            player.removeResource(new Wood(), 1);
            board.setTileOwner(pos, player);
            board.setTileBuilding(pos, port);
            player.addBuilding(port, 1);
            System.out.println(player.getName() + " a construit un port à la position " + pos);
        } else {
            System.out.println("Impossible de construire un port à la position " + pos);
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Construire un port (1 bois, 2 moutons)");
    }
}

