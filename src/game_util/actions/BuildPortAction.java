package game_util.actions;

import game_util.*;
import game_util.building.Port;
import game_util.resource.Sheep;
import game_util.resource.Wood;

/**
 * action to build a port
 */
public class BuildPortAction implements Actions {

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        Port port = new Port();
        return port.canBuild(player);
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
        return port.canBuildAt(board, pos) 
            && port.isAquaticTileNextTo(board, pos) 
            && port.canBuildPortOnIsland(board, player);
            // vérifier si la méthode hasPort n'est pas obsolète
            // étant donner que le player a une liste de batiment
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
            player.removeResource(new Sheep(), 1);
            player.removeResource(new Wood(), 2);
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

