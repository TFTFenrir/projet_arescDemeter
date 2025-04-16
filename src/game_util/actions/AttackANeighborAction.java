package game_util.actions;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.building.Army;
import game_util.building.Camp;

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
        return true;
        
    } 

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the player can do the action, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        if (board.getTile(pos) == null) {
            return false;
        }
        if (board.getTile(pos).getOwner() == null) {
            return false;
        }
        if (!(board.getTile(pos).getBuilding() instanceof Army) && !(board.getTile(pos).getBuilding() instanceof Camp)) {
            return false;
        }
        int range = 0;
        if (board.getTile(pos).getBuilding() instanceof Army) {
            range = (int) (board.getSize() * 0.2);
        } else if (board.getTile(pos).getBuilding() instanceof Camp) {
            range = (int) (board.getSize() * 0.4);
        }
        for (Position neighbor : board.getNeighborsWithinRange(pos, range)) {
            if (board.getTile(neighbor) == null) {
                continue;
            }
            if (board.getTile(neighbor) != null && board.getTile(neighbor).getBuilding() instanceof Army || board.getTile(neighbor).getBuilding() instanceof Camp) {
            return true;
            }
        }
        return false;
    }
    /**
     * do the action, what is build something on the board
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {
            Army attackingArmy = (Army) board.getTile(pos).getBuilding();
            int attackingWarriors = attackingArmy.getNbWarrior();

            Position targetPosition = null;
            for (Position neighbor : board.getNeighborsWithinRange(pos, (int) (board.getSize() * 0.4))) {
                if (board.getTile(neighbor) != null && board.getTile(neighbor).getBuilding() instanceof Army) {
                    targetPosition = neighbor;
                    break;
                }
            }

            if (targetPosition == null) {
                return;
            }

            Army defendingArmy = (Army) board.getTile(targetPosition).getBuilding();
            int defendingWarriors = defendingArmy.getNbWarrior();

            int attackingDice = attackingWarriors <= 3 ? 1 : (attackingWarriors <= 7 ? 2 : 3);
            int defendingDice = defendingWarriors <= 3 ? 1 : (defendingWarriors <= 7 ? 2 : 3);

            int attackingSum = 0;
            int defendingSum = 0;

            for (int i = 0; i < attackingDice; i++) {
                attackingSum += (int) (Math.random() * 6) + 1;
            }

            for (int i = 0; i < defendingDice; i++) {
                defendingSum += (int) (Math.random() * 6) + 1;
            }

            if (attackingSum > defendingSum) {
                defendingArmy.removeWarrior(1);
                if (defendingArmy.getNbWarrior() <= 0) {
                    board.getTile(targetPosition).setBuilding(null);
                }
            } else {
                attackingArmy.removeWarrior(1);
                if (attackingArmy.getNbWarrior() <= 0) {
                    board.getTile(pos).setBuilding(null);
                }
            }
        }
    }

    public String toString() {
        return "Attack a neighbor";
    }
    
}
