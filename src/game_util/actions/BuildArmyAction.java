package game_util.actions;

import game_util.*;
import game_util.building.Army;

/**
 * Action to build an army
 */
public class BuildArmyAction implements Actions {

    /**
     * Check if it is possible to build an army
     * @param board the board of the game
     * @param player the player who wants to build the army
     * @param pos the position where the army will be built
     * @return true if it is possible to build an army, false otherwise
     */
    public boolean isPossible(Board board, Player player, Position pos) {
        Army army = new Army();
        return army.canBuild(player) && army.canBuildAt(board, pos);
    }

    /**
     * Build an army
     * @param board the board of the game
     * @param player the player who wants to build the army
     * @param pos the position where the army will be built
     */
    public void build(Board board, Player player, Position pos) {
        board.buildArmy(player, pos);
    }

    /**
     * Display the action
     */
    public void display() {
        System.out.println("4. Construire une armée (1 guerrier, 1 bois, 1 mouton, 1 blé)");
    }
}
