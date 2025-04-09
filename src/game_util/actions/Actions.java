package game_util.actions;

import game_util.*;

/**
 * interface to represent the actions that can be done by a player
 */
public interface Actions {

    
    /**
     * check if the player have the resources to do the action
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Board board, Player player);

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Player player, Position pos);
    
    /**
     * do the action, what is build something on the board
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos);

    /**
     * display the action
     */
    public String toString();
}
