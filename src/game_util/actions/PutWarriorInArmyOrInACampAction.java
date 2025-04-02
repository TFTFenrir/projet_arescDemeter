package game_util.actions;
import game_util.building.*;
import game_util.resource.Warrior;
import game_util.Board;
import game_util.Player;
import game_util.Position;

public class PutWarriorInArmyOrInACampAction implements Actions {

    public boolean canBeExecute(Board board, Player player, Position pos) {
        return (((Army)board.getTile(pos).getBuilding()).notMaxWarrior() || player.getWarriorCount() > 0);
    }

    public void execute(Board board, Player player, Position pos) {
        if (canBeExecute(board, player, pos)) {
            ((Army)board.getTile(pos).getBuilding()).addWarrior(1);
            player.removeResource(new Warrior(),1);     
            System.out.println( "Le soldat a bien été ajouter");
        } else {
            System.out.println("Impossible de mettre un guerrier dans une armée ou dans un camp à la position " + pos);
        }
    }

    public String toString() {
        return ("3. Mettre un guerrier dans une armée ou dans un camp");
    }
}
