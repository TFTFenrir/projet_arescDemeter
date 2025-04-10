package game_util.actions;

import game_util.*;
import game_util.building.*;
import static game_util.building.Camp.*;
import game_util.resource.*;
import java.util.Map;

/**
 * action to build a camp
 */
public class BuildCampAction implements Actions {

    /**
     * verify if the player can build a camp with his resources
     * @param player the player who wants to build the camp
     * @return boolean if the camp can be built with the resources of the player
     */
    public boolean canBeExecuted(Player player) {
        Map<Resource, Integer> resources = player.getAllResources();
        Map<Building, Integer> batiments = player.getAllBuildings();
        boolean hasArmy = false;
        boolean hasEnoughOre = false;
        boolean hasEnoughWood = false;

        for (Map.Entry<Building, Integer> entry : batiments.entrySet()) {
            if (entry.getKey() instanceof Army) {
                hasArmy = true;
            }
        }

        for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
            if (entry.getKey() instanceof Wood) {
                hasEnoughWood = entry.getValue() >= Camp.nbMinToBuildCampWood;
            }
            if (entry.getKey() instanceof Ore) {
                hasEnoughOre = entry.getValue() >= Camp.nbMinToBuildCampOre;
            }
        }

        return hasEnoughOre && hasEnoughWood && hasArmy;
    }

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        return board.getTile(pos).getBuilding() instanceof Army && board.getTile(pos).getOwner().getName().equals(player.getName());
    }

    /**
     * build a camp
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        Camp camp = new Camp();
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {
            player.removeResource(new Wood(), Camp.nbMinToBuildCampWood);
            player.removeResource(new Ore(), Camp.nbMinToBuildCampOre);
            board.setTileBuilding(pos, camp);
            player.addBuilding(camp, 1);
            player.removeBuilding(army, 1);
            System.out.println(player.getName() + " a amélioré son armée en camp à la position " + pos);
        } else {
            System.out.println("Impossible d'améliorer l'armée en camp à la position " + pos);
            System.out.println(player.getAllResources().toString());
            System.out.println(player.getAllBuildings().toString());
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Construire un camp (2 bois, 3 minerais)");
    }
}
