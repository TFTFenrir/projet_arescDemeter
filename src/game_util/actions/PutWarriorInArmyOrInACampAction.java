package game_util.actions;
import game_util.building.*;
import game_util.resource.Warrior;
import game_util.Board;
import game_util.Player;
import game_util.Position;

/**
 * class to represent the action of putting a warrior in an army or in a camp
 */
public class PutWarriorInArmyOrInACampAction implements Actions {

    /**
     * check if the player can put a warrior in the camp/army at a position given
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Board board, Player player, Position pos) {
        return (((Army)board.getTile(pos).getBuilding()).notMaxWarrior() || player.getWarriorCount() > 0);
    }

    /**
     * Add a warrior
     * @param player the player who want to build the army
     * @param pos the position of the army
     * @return true if the army is built, else false
     */   
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(board, player, pos)) {
            ((Army)board.getTile(pos).getBuilding()).addWarrior(1);
            player.removeResource(new Warrior(),1);     
            System.out.println( "Le soldat a bien été ajouter");
        } else {
            System.out.println("Impossible de mettre un guerrier dans une armée ou dans un camp à la position " + pos);
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("7. Mettre un guerrier dans une armée ou dans un camp");
    }

}
