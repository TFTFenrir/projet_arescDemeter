package game_util.actions;

/**
 * class to represent the action of adding 5 warriors to the stock
 */
public class Add5WarriorToTheStockAction implements Actions {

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
     * add 5 warriors to the stock
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        // Implementation for adding 5 warriors to the stock goes here.
    }

    /**
     * display the action
     */
    public String toString() {
        return "Ajouter 5 guerriers au stock";
    }
}
