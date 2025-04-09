package game_util.actions;

/**
 * action to trade without port
 */
public class TradeWithoutPortAction implements Actions {

    //TODO

    /**
     * check if the action is possible
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Board board, Player player, Position pos) {
        return true;
    }

    /**
     * trade without port
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        // Implementation for trading without a port goes here.
    }

    /**
     * display the action
     */
    public String toString() {
        return "Échanger sans port";
    }
}
