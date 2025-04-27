package game_util.actions;

import java.util.Map;
import java.util.Scanner;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.building.*;
import game_util.resource.Resource;

/**
 * class to represent the action of trade resources with a port
 */
public class TradeWithPortAction implements Actions {

    /**
     * attributes of the class
     */
    private int nbMinRessourcesToTradeWithAPort = 2;

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player, Board board) {
        boolean hasPort = false;
        for(Map.Entry<Building, Integer> entry : player.getAllBuildings().entrySet()){
            if (entry.getKey() instanceof Port){
                hasPort = true;
                break;
            }
        }
        if (!hasPort){
            return false; 
        }
        for (Map.Entry<Resource, Integer> entry : player.getAllResources().entrySet()){
            if (entry.getValue() > nbMinRessourcesToTradeWithAPort){
                return true; // Return True if one of the resources can be trade
            }
        }
        return false; // Return false if none of the player's resources can be trade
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
     * Add a warrior
     * @param player the player who want to build the army
     * @param pos the position of the army
     * @return true if the army is built, else false
     */   
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(player,board) && canBeExecutedAt(board, pos, player)) {  
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.println("Entrez le nom de la ressource que vous voulez échanger (quantité >= 3) : ");
                String resourceToTrade = scanner.nextLine().trim();
                
                System.out.println("Entrez le nom de la ressource que vous voulez recevoir : ");
                String resourceToReceive = scanner.nextLine().trim();
                
                player.exchangeRessources(resourceToTrade, resourceToReceive);
            }
        }
        else {
            System.out.println("Action impossible");
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Échanger avec un port");
    }

}
