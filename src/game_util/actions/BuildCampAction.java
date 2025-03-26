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
     * verify if the player can build a camp at a specific position
     * @param board the board of the game
     * @param pos the position where the player wants to build the camp
     * @param player the player who wants to build the camp
     * @return boolean if the camp can be built
     */
    public boolean isPossible(Board board, Player player, Position pos) {
        Map<Resource, Integer> resources = player.getAllResources();
        Map<Building, Integer> batiments = player.getAllBuildings();
        boolean hasArmy = false;
        boolean hasEnoughtOre = false;
        boolean hasEnoughtWood = false;

        for (Map.Entry<Building, Integer> entry : batiments.entrySet()) {
            if (entry.getKey() instanceof Army) {
                hasArmy = true;
            }
        }

        for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
            if (entry.getKey() instanceof Wood) {
                hasEnoughtWood = entry.getValue() >= nbMinToBuildCampWood;
            }
            if (entry.getKey() instanceof Ore) {
                hasEnoughtOre = entry.getValue() >= nbMinToBuildCampOre;
            }
        }

        boolean canBuildAtPosition = board.getTile(pos).getBuilding() instanceof Army && board.getTile(pos).getOwner().getName().equals(player.getName());

        return hasEnoughtOre && hasEnoughtWood && hasArmy && canBuildAtPosition;
    }

    /**
     * build a camp
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void build(Board board, Player player, Position pos) {
        Camp camp = new Camp();
        if (isPossible(board, player, pos)) {
            player.removeResource(new Wood(), Camp.nbMinToBuildCampWood);
            player.removeResource(new Ore(), Camp.nbMinToBuildCampOre);
            board.setTileBuilding(pos, camp);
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
    public void display() {
        System.out.println("5. Construire un camp (2 bois, 3 minerais)");
    }
}
