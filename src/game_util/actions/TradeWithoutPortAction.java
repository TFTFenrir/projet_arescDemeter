package game_util.actions;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Resource;
import game_util.resource.Warrior;

import java.util.Map;
import java.util.Scanner;

/**
 * action to trade without port
 */
public class TradeWithoutPortAction implements Actions {

    /**
     * attributes of the class
     */
    private int nbMinRessourcesToTradeWithoutAPort = 3;

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        for (Map.Entry<Resource, Integer> entry : player.getAllResources().entrySet()){
            if (entry.getValue() >= nbMinRessourcesToTradeWithoutAPort && !(entry.getKey() instanceof Warrior)){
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
     * trade without port
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {
            Scanner scanner = new Scanner(System.in);
            boolean validTrade = false;
            do {
                System.out.println("Entrez le nom de la ressource que vous voulez échanger (quantité >= 3) : ");
                String resourceToTrade = scanner.nextLine().trim();
                System.out.println("Entrez le nom de la ressource que vous voulez recevoir : ");
                String resourceToReceive = scanner.nextLine().trim();
                Resource resourceToTradeObj = null;
                for (Resource r : player.getAllResources().keySet()) {
                    if (r.getName().equals(resourceToTrade)) {
                        resourceToTradeObj = r;
                        break;
                    }
                }
                if (player.getQuantityOfResource(resourceToTradeObj) >= 3){ 
                player.exchangeRessources(resourceToTrade, resourceToReceive);
                validTrade = true;
                } else {
                    System.out.println("Vous n'avez pas assez de ressources à échanger.");
                    System.out.println("Veuillez entrer une autre ressource à échanger.");
                } 
            } while (!validTrade);
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Échanger sans port");
    }
}
