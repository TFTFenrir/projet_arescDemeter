package game_util.actions;

import game_util.*;
import game_util.resource.*;

/**
 * action buy a secret weapon
 */
public class BuySecretWeaponAction implements Actions {

    /**
     * attributes of the class
     */
    private static final int nbMinOreToBuySecretWeapon = 5;
    private static final int nbMinWoodToBuySecretWeapon = 3;
    private static final int nbMinWheatToBuySecretWeapon = 2;

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        Ore ore = new Ore();
        Wheat wheat = new Wheat();
        Wood wood = new Wood();
        // Map<Resource, Integer> resources = player.getAllResources();

        boolean hasEnoughOre = player.getQuantityOfResource(ore) >= nbMinOreToBuySecretWeapon; //resources.getOrDefault(new Ore(), 0) >= nbMinOreToBuySecretWeapon;
        boolean hasEnoughWood = player.getQuantityOfResource(wood) >= nbMinWoodToBuySecretWeapon; //resources.getOrDefault(new Wood(), 0) >= nbMinWoodToBuySecretWeapon;
        boolean hasEnoughWheat = player.getQuantityOfResource(wheat) >= nbMinWheatToBuySecretWeapon; //resources.getOrDefault(new Wheat(), 0) >= nbMinWheatToBuySecretWeapon;
        return hasEnoughOre && hasEnoughWood && hasEnoughWheat;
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
     * buy a secret weapon
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {
            player.removeResource(new Ore(), nbMinOreToBuySecretWeapon);
            player.removeResource(new Wood(), nbMinWoodToBuySecretWeapon);
            player.removeResource(new Wheat(), nbMinWheatToBuySecretWeapon);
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
        return ("Acheter une arme secrète (5 minerais, 3 bois, 2 blé)");
    }
}
