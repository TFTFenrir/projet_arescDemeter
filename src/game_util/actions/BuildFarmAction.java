package game_util.actions;

import java.util.Map;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;

import static game_util.building.Farm.*;

/**
 * action to build a farm
 */
public class BuildFarmAction implements Actions {

    /**
     * verify if the player can build a farm with his resources and at the specified position
     * @param board the board of the game
     * @param pos the position where the player wants to build the farm
     * @param player the player who wants to build the farm
     * @return boolean if the farm can be built
     */
    public boolean isPossible(Board board, Position pos, Player player) {
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasEnoughtOre = false;
        boolean hasEnoughtWood = false;

        for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
            if (entry.getKey() instanceof Ore) {
                hasEnoughtOre = entry.getValue() >= nbMinOreToBuildFarm;
            }
            if (entry.getKey() instanceof Wood) {
                hasEnoughtWood = entry.getValue() >= nbMinWoodToBuildFarm;
            }
        }

        boolean canBuildAtPosition = (!(board.getTile(pos) instanceof Sea) && board.getTile(pos).getOwner() == null);

        return hasEnoughtOre && hasEnoughtWood && canBuildAtPosition;
    }

    /**
     * build a farm
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void build(Board board, Player player, Position pos) {
        board.buildFarm(player, pos);
    }

    /**
     * display the action
     */
    public void display() {
        System.out.println("1. Construire une ferme (1 bois, 1 minerai)");
    }
}
