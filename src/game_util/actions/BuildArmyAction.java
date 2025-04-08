package game_util.actions;

import game_util.*;
import game_util.building.*;
import static game_util.building.Army.*;
import game_util.resource.*;
import game_util.tile.terrestre.Terrestrial;
import java.util.*;

/**
 * Action to build an army
 */
public class BuildArmyAction implements Actions {

    /**
     * verify if an army can be built with the resources of a player and at the specified position
     * @param board the board of the game
     * @param pos the position where the player wants to build the army
     * @param player the player who wants to build the army
     * @return boolean if the army can be built
     */
    public boolean canBeExecuted(Board board, Player player, Position pos) {
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasEnoughWarrior = false;
        boolean hasEnoughWheat = false;
        boolean hasEnoughWood = false;
        boolean hasEnoughSheep = false;

        for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
            if (entry.getKey() instanceof Warrior) {
                hasEnoughWarrior = entry.getValue() >= nbMinToBuildArmyWarrior;
            }
            if (entry.getKey() instanceof Wheat) {
                hasEnoughWheat = entry.getValue() >= nbMinToBuildArmyWheat;
            }
            if (entry.getKey() instanceof Wood) {
                hasEnoughWood = entry.getValue() >= nbMinToBuildArmyWood;
            }
            if (entry.getKey() instanceof Sheep) {
                hasEnoughSheep = entry.getValue() >= nbMinToBuildArmySheep;
            }
        }

        boolean canBuildAtPosition = (board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null;

        return hasEnoughWarrior && hasEnoughWheat && hasEnoughWood && hasEnoughSheep && canBuildAtPosition;
    }

    /**
     * build a camp
     * @param player the player who want to build the army
     * @param pos the position of the army
     * @return true if the army is built, else false
     */
    public void execute(Board board, Player player, Position pos) {
        Army army = new Army();
        if (canBeExecuted(board, player, pos)) {
            player.removeResource(new Wood(), Army.nbMinToBuildArmyWood);
            player.removeResource(new Wheat(), Army.nbMinToBuildArmyWheat);
            player.removeResource(new Sheep(), Army.nbMinToBuildArmySheep);
            player.removeResource(new Warrior(), Army.nbMinToBuildArmyWarrior);
            board.setTileOwner(pos, player); // Set the owner of the tile
            board.setTileBuilding(pos, army);
            player.addBuilding(army, 1);
            System.out.println(player.getName() + " a construit une armée à la position " + pos);
        }
        System.out.println("Impossible de construire une armée à la position " + pos);
    }

    /**
     * Display the action
     */
    public String toString() {
        return ("4. Construire une armée (1 guerrier, 1 bois, 1 mouton, 1 blé)");
    }

}
