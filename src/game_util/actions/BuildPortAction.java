package game_util.actions;

import game_util.*;
import game_util.building.Port;

/**
 * action to build a port
 */
public class BuildPortAction implements Actions {

    /**
     * check if the action is possible
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     * @return true if the action is possible, false otherwise
     */
    public boolean isPossible(Board board, Player player, Position pos) {
        Port port = new Port();
        return port.canBuild(board, player, pos);
    }

    /**
     * build a port
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void build(Board board, Player player, Position pos) {
        board.buildPort(player, pos);
    }

    /**
     * display the action
     */
    public void display() {
        System.out.println("2. Construire un port (1 bois, 2 moutons)");
    }
}

