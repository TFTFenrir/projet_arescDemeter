package game_util.actions;

import game_util.*;
import game_util.building.Camp;

/**
 * action to build a camp
 */
public class BuildCampAction implements Actions {

    /**
     * check if the action is possible
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     * @return true if the action is possible, false otherwise
     */
    public boolean isPossible(Board board, Player player, Position pos) {
        Camp camp = new Camp();
        return camp.canUpgrade(board, pos, player);
    }

    /**
     * build a camp
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void build(Board board, Player player, Position pos) {
        board.upgradeArmy(player, pos);
    }

    /**
     * display the action
     */
    public void display() {
        System.out.println("5. Construire un camp (2 bois, 3 minerais)");
    }
}
