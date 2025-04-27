package game_util.actions;

import game_util.*;
import game_util.resource.*;
/**
 * class to represent the action of adding 5 warriors to the stock
 */
public class Add5WarriorToTheStockAction implements Actions {

    /**
     * attributes of the class
     */
    int nbMinToAdd5WarriorOre = 2;
    int nbMinToAdd5WarriorWheat = 1;
    int nbMinToAdd5WarriorSheep = 2;

    /**
     * check if the player can build an army
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player , Board board) {
        return player.hasResource(new Ore(), nbMinToAdd5WarriorOre) &&
               player.hasResource(new Wheat(), nbMinToAdd5WarriorWheat) &&
               player.hasResource(new Sheep(), nbMinToAdd5WarriorSheep);
    }
    
    /**
     * check if the action is possible
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true in all case, because the action don't need a position to be done
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        return true;
    }

    /**
     * add 5 warriors to the stock
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(player, board) && canBeExecutedAt(board, pos, player)) {
            player.removeResource(new Ore(), nbMinToAdd5WarriorOre);
            player.removeResource(new Wheat(), nbMinToAdd5WarriorWheat);
            player.removeResource(new Sheep(), nbMinToAdd5WarriorSheep);
            player.addResource(new Warrior(), 5);
            System.out.println(player.getName() + " a ajouté 5 guerriers à son stock !");
        } else {
            System.out.println(player.getName() + " n'a pas assez de ressources pour ajouter 5 guerriers à son stock stock !");
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Ajouter 5 Warrior au stock (2 Ore, 1 Wheat, 2 Sheep)");
    }
}
