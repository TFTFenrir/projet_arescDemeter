package game_util.actions;

/**
 * class to represent the action of attacking a neighbor
 */
public class AttackANeighborAction implements Actions {

    public boolean canBeExecuted(Board board, Player player, Position pos) {
        // Check if the action is possible
        //TODO
    } 

    public boolean canBeExecutedAt(Board board, Player player, Position pos) {
        // Check if the action is possible at a given position
        //TODO
    }
    
    public void execute(Board board, Player player, Position pos) {
        // Execute the action
        //TODO
    }

    public String toString() {
        return "Attack a neighbor";
    }
    
}
