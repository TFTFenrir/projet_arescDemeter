package game_util.actions;

import java.util.Map;

import game.Demeter;
import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Thief;
import game_util.resource.Wheat;
import game_util.resource.Wood;

/**
 * Action to buy a thief
 */
public class BuyThiefAction implements Actions{

    /**
     * attributes of the class
     */
    protected Board board;
    private static final int nbMinOreToBuyThief = 1;
    private static final int nbMinWoodToBuyThief = 1;
    private static final int nbMinWheatToBuyThief = 1;
    
    /**
     * check if the player have the resources to do the action
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        if (this.getNbThiefs > 0){
            Map<Resource, Integer> resources = player.getAllResources();
            boolean hasEnoughOre = false;
            boolean hasEnoughWood = false;
            boolean hasEnoughWheat = false;
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getKey() instanceof Ore){
                    hasEnoughOre = entry.getValue() >= nbMinOreToBuyThief;
                }
                if (entry.getKey() instanceof Wood){
                    hasEnoughWood = entry.getValue() >= nbMinWoodToBuyThief;
                }
                if (entry.getKey() instanceof Wheat){
                    hasEnoughWheat = entry.getValue() >= nbMinWheatToBuyThief;
                }
            }
            return hasEnoughOre && hasEnoughWood && hasEnoughWheat;
        }
        return false;
    }

    public boolean canBeExecuted(Player player, int nbThiefs){
        if (nbThiefs > 0){
            Map<Resource, Integer> resources = player.getAllResources();
            boolean hasEnoughOre = false;
            boolean hasEnoughWood = false;
            boolean hasEnoughWheat = false;
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getKey() instanceof Ore){
                    hasEnoughOre = entry.getValue() >= nbMinOreToBuyThief;
                }
                if (entry.getKey() instanceof Wood){
                    hasEnoughWood = entry.getValue() >= nbMinWoodToBuyThief;
                }
                if (entry.getKey() instanceof Wheat){
                    hasEnoughWheat = entry.getValue() >= nbMinWheatToBuyThief;
                }
            }
            return hasEnoughOre && hasEnoughWood && hasEnoughWheat;
        }
        return false;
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
            player.removeResource(new Ore(), nbMinOreToBuyThief);
            player.removeResource(new Wood(), nbMinWoodToBuyThief);
            player.removeResource(new Wheat(), nbMinWheatToBuyThief);
            player.addResource(new Thief(), 1);
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Acheter un voleur (1 ore, 1 bois, 1  wheat)");
    }
    
}
