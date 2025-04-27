package game_util.actions;

import game_util.*;
import game_util.building.*;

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
    * Check if the player can do the action at a position given
    * @param board the board of the game
    * @param pos the position where the action will be done
    * @param player the player who wants to do the action
    * @return true if the player can do the action, false otherwise
    */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
       if (board.getTile(pos) == null) {
           System.out.println("La position spécifiée est invalide (aucune tuile à cette position).");
           return false;
       }
       if (board.getTile(pos).getOwner() == null) {
           System.out.println("La tuile spécifiée n'a pas de propriétaire.");
           return false;
       }
       if (!(board.getTile(pos).getBuilding() instanceof Army) && !(board.getTile(pos).getBuilding() instanceof Camp)) {
           System.out.println("La tuile spécifiée ne contient ni une armée ni un camp.");
           return false;
       }

       int range = 0;
       if (board.getTile(pos).getBuilding() instanceof Army) {
           range = board.getHeight() > board.getWidth() ? (int) (board.getHeight() * 0.1) : (int) (board.getWidth() * 0.1);
       } else if (board.getTile(pos).getBuilding() instanceof Camp) {
           range = board.getHeight() > board.getWidth() ? (int) (board.getHeight() * 0.2) : (int) (board.getWidth() * 0.2);
       }
       if (range == 0){
        range = 1;
       }

       boolean hasValidNeighbor = false;
       for (Position neighbor : board.getNeighborsWithinRange(pos, range)) {
           if (neighbor.getX() < 0 || neighbor.getX() >= board.getWidth() || 
               neighbor.getY() < 0 || neighbor.getY() >= board.getHeight()) {
               continue; // Ignore les positions hors limites
           }
           if (board.getTile(neighbor) != null && 
               (board.getTile(neighbor).getBuilding() instanceof Army || 
                board.getTile(neighbor).getBuilding() instanceof Camp)) {
               hasValidNeighbor = true;
               break;
           }
       }

       if (!hasValidNeighbor) {
           System.out.println("Aucun voisin valide à attaquer dans la portée spécifiée.");
           return false;
       }

       return true;
    }   

    /**
     * do the action, what is build something on the board
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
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
            int range =  (int) (board.getWidth() * 0.4) < 1 ? 1 : (int) (board.getWidth() * 0.4);
            Position targetPosition = null;
            for (Position neighbor : board.getNeighborsWithinRange(pos, range)) {
                if (board.getTile(neighbor) != null && board.getTile(neighbor).getBuilding() instanceof Army && board.getTile(neighbor).getOwner() != player) {
                    targetPosition = neighbor;
                    break;
                }
            }

            if (targetPosition == null) {
                System.out.println("Aucun voisin valide à attaquer.");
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

            System.out.println("Attaque : " + attackingSum + " (avec " + attackingDice + " dés)");
            System.out.println("Défense : " + defendingSum + " (avec " + defendingDice + " dés)");

            if (attackingSum > defendingSum) {
                System.out.println("L'attaque réussit !");
                defendingArmy.removeWarrior(1);
                System.out.println("Guerriers restants dans l'armée défensive : " + defendingArmy.getNbWarrior());
                if (defendingArmy.getNbWarrior() <= 0) {
                    board.getTile(targetPosition).setBuilding(null);
                    board.getTile(targetPosition).setOwner(null);
                    System.out.println("L'armée défensive a été détruite !");
                }
            } else {
                System.out.println("La défense tient bon !");
                attackingArmy.removeWarrior(1);
                System.out.println("Guerriers restants dans l'armée attaquante : " + attackingArmy.getNbWarrior());
                if (attackingArmy.getNbWarrior() <= 0) {
                    board.getTile(pos).setBuilding(null);
                    board.getTile(pos).setOwner(null);
                    System.out.println("L'armée attaquante a été détruite !");
                }
            }
        } else {
            System.out.println("L'attaque ne peut pas être exécutée.");
        }
    }

    public String toString() {
        return "Attaquer un voisin";
    }
    
}
