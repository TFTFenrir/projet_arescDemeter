package game_util.actions;

public class PutWarriorInArmyOrInACampAction implements Actions {

    public boolean canBeExecute(Board board, Player player, Position pos) {
        return false;
    }

    public void execute(Board board, Player player, Position pos) {
        if (canBeExecute(board, player, pos)) {
            
        } else {
            System.out.println("Impossible de mettre un guerrier dans une armée ou dans un camp à la position " + pos);
        }
    }

    public String toString() {
        return ("3. Mettre un guerrier dans une armée ou dans un camp");
    }
}
