package game_util.actions;

import java.util.Map;

import game_util.*;
import game_util.resource.*;

/**
 * action buy a secret weapon
 */
public class BuySecretWeapon implements Actions {

    /**
     * attributes of the class
     */
    private static final int REQUIRED_ORE = 5;
    private static final int REQUIRED_WOOD = 3;
    private static final int REQUIRED_WHEAT = 2;

    /**
     * check if the action is possible
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Board board, Player player, Position pos) {
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasEnoughOre = resources.getOrDefault(new Ore(), 0) >= REQUIRED_ORE;
        boolean hasEnoughWood = resources.getOrDefault(new Wood(), 0) >= REQUIRED_WOOD;
        boolean hasEnoughWheat = resources.getOrDefault(new Wheat(), 0) >= REQUIRED_WHEAT;
        return hasEnoughOre && hasEnoughWood && hasEnoughWheat;
    }

    /**
     * buy a secret weapon
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(board, player, pos)) {
            player.removeResource(new Ore(), REQUIRED_ORE);
            player.removeResource(new Wood(), REQUIRED_WOOD);
            player.removeResource(new Wheat(), REQUIRED_WHEAT);
            player.addResource(new SecretWeapon(), 1);
            System.out.println(player.getName() + " a acheté une arme secrète !");
        } else {
            System.out.println("Impossible d'acheter une arme secrète : ressources insuffisantes.");
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return "Acheter une arme secrète (5 minerais, 3 bois, 2 blé)";
    }
}
