package game_util.actions;

import game_util.Board;
import game_util.Player;

/**
 * class to represent the action of attacking a neighbor
 */
public class AttackANeighborAction implements Actions {

    /**
     * check if the player can attack a neighbor
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        // Check if the action is possible
        //TODO
    } 

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        // Check if the action is possible at a given position
        //TODO
    }
    
    /**
     * do the action, what is build something on the board
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        // Execute the action
        //TODO
    }

    public String toString() {
        return "Attack a neighbor";
    }
    
}
