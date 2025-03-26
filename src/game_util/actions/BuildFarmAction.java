package game_util.actions;

import game_util.*;
import game_util.building.*;
import static game_util.building.Farm.*;
import game_util.resource.*;
import game_util.tile.aquatique.Sea;
import java.util.Map;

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
    public boolean canBeExecute(Board board, Player player, Position pos) {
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
     * @param player the player who want to build the farm
     * @param pos the position of the farm
     */
    public void execute(Board board, Player player, Position pos) {
        Farm farm = new Farm();
        if (canBeExecute(board, player, pos)) {
            player.removeResource(new Ore() , 1);
            player.removeResource(new Ore(), 1);
            board.setTileOwner(pos, player);
            board.setTileBuilding(pos, farm);
            player.addBuilding(farm, 1);
            System.out.println(player.getName() + " a construit une ferme à la position " + pos);
        } else {
            System.out.println("Impossible de construire une ferme à la position " + pos);
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("1. Construire une ferme (1 bois, 1 minerai)");
    }
}
