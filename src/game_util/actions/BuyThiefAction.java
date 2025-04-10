package game_util.actions;

import java.util.Map;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.SecretWeapon;
import game_util.resource.Thief;
import game_util.resource.Wheat;
import game_util.resource.Wood;

/**
 * Action to buy a thief
 */
public class BuyThiefAction implements Actions{
    

    /**
     * check if the action is possible
     * @param board the board
     * @param player the player
     * @param pos the position
     */
    public boolean canBeExecuted(Board board, Player player, Position pos) {
        if (board.nbThiefs > 0){
            Map<Resource, Integer> resources = player.getAllResources();
            boolean hasEnoughOre = false;
            boolean hasEnoughWood = false;
            boolean hasEnoughWheat = false;
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getKey() instanceof Ore){
                    hasEnoughOre = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wood){
                    hasEnoughWood = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wheat){
                    hasEnoughWheat = entry.getValue() >= 1;
                }
            }
            return hasEnoughOre && hasEnoughWood && hasEnoughWheat;
        }
        return false;
    }
    
    /**
     * buy a secret weapon
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        if (canBuyThief(player)){
            player.removeResource(new Ore(),1);
            player.removeResource(new Wood(),1);
            player.removeResource(new Wheat(),1);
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
