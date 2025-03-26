package game_util.actions;

import game_util.*;
import game_util.building.Farm;

/**
 * action to build a farm
 */
public class BuildFarmAction implements Actions {

    /**
     * check if the action is possible
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     * @return true if the action is possible, false otherwise
     */
    public boolean isPossible(Board board, Player player, Position pos) {
        Farm farm = new Farm();
        return farm.canBuild(player) && farm.canBuildAt(board, pos);
    }

    /**
     * build a farm
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void build(Board board, Player player, Position pos) {
        board.buildFarm(player, pos);
    }

    /**
     * display the action
     */
    public void display() {
        System.out.println("1. Construire une ferme (1 bois, 1 minerai)");
    }
}
