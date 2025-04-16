package game_util.actions;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Sheep;
import game_util.resource.Warrior;
import game_util.resource.Wheat;
import java.util.Map;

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
    public boolean canBeExecuted(Player player) {
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasEnoughOre = false;
        boolean hasEnoughWheat = false;
        boolean hasEnoughSheep = false;

        for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
            if (entry.getKey() instanceof Ore) {
                hasEnoughOre = entry.getValue() >= nbMinToAdd5WarriorOre;
            }
            if (entry.getKey() instanceof Wheat) {
                hasEnoughWheat = entry.getValue() >= nbMinToAdd5WarriorWheat;
            }
            if (entry.getKey() instanceof Sheep) {
                hasEnoughSheep = entry.getValue() >= nbMinToAdd5WarriorSheep;
            }
        }
        return hasEnoughOre && hasEnoughWheat && hasEnoughSheep;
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
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {
            player.removeResource(new Ore(), nbMinToAdd5WarriorOre);
            player.removeResource(new Wheat(), nbMinToAdd5WarriorWheat);
            player.removeResource(new Sheep(), nbMinToAdd5WarriorSheep);
            player.addResource(new Warrior(), 5);
            System.out.println(player.getName() + " a ajouté 5 guerriers au stock !");
        } else {
            System.out.println(player.getName() + " n'a pas assez de ressources pour ajouter 5 guerriers au stock !");
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Ajouter 5 guerriers au stock (2 minerais, 1 blé, 2 moutons)");
    }
}
