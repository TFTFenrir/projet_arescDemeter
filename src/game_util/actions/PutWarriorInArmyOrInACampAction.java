package game_util.actions;
import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.building.*;
import game_util.resource.Warrior;
import game_util.tile.Tile;

/**
 * class to represent the action of putting a warrior in an army or in a camp
 */
public class PutWarriorInArmyOrInACampAction implements Actions {

    /**
     * attributes of the class
     */
    private static final int nbMinWarriorToHaveForAdding = 1;

    /**
     * check if the player can put a warrior in the camp/army at a position given
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        return player.getWarriorCount() >= nbMinWarriorToHaveForAdding;
    }

    /**
     * check if the action is possible
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true in all case, because the action don't need a position to be done
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        // return ((Army)board.getTile(pos).getBuilding()).notMaxWarrior();
        Tile tile = board.getTile(pos);
        return (tile.getBuilding() instanceof Army);
    }

    /**
     * Add a warrior
     * @param board the board of the game
     * @param player the player who want to build the army
     * @param pos the position of the army
     * @return true if the army is built, else false
     */   
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {
            // Remove the resources from the player
            player.removeResource(new Warrior(), 1);
            ((Army)board.getTile(pos).getBuilding()).addWarrior(1);    
            System.out.println( "Le soldat a bien été ajouté");
        } else {
            System.out.println("Impossible de mettre un guerrier dans une armée ou dans un camp à la position " + pos);
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Mettre un warrior dans une armée ou dans un camp");
    }

}
