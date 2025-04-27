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
    public boolean canBeExecuted(Player player, Board board) {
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
        if (canBeExecuted(player,board) && canBeExecutedAt(board, pos, player)) {
            Scanner scanner = new Scanner(System.in);
            boolean validTrade = false;
    
            do {
                System.out.println("Entrez le nom de la ressource que vous voulez échanger (quantité >= 3) : ");
                String resourceToTrade = scanner.nextLine().trim();
                Resource resourceToTradeObj = null;
    
                // Vérifie si la ressource existe parmi les ressources du joueur
                for (Resource r : player.getAllResources().keySet()) {
                    if (r.getName().equalsIgnoreCase(resourceToTrade)) {
                        resourceToTradeObj = r;
                        break;
                    }
                }
    
                if (resourceToTradeObj == null) {
                    System.out.println("La ressource spécifiée n'existe pas ou est mal orthographiée. Veuillez réessayer.");
                    continue; // Redemande une ressource valide
                }
    
                if (player.getQuantityOfResource(resourceToTradeObj) < 3) {
                    System.out.println("Vous n'avez pas assez de cette ressource pour l'échanger (quantité requise >= 3).");
                    continue; // Redemande une ressource valide
                }
    
                System.out.println("Entrez le nom de la ressource que vous voulez recevoir : ");
                String resourceToReceive = scanner.nextLine().trim();
    
                // Vérifie si la ressource à recevoir est valide (elle peut ne pas être possédée par le joueur)
                Resource resourceToReceiveObj = null;
                for (Resource r : player.getAllResources().keySet()) {
                    if (r.getName().equalsIgnoreCase(resourceToReceive)) {
                        resourceToReceiveObj = r;
                        break;
                    }
                }
    
                if (resourceToReceiveObj == null) {
                    System.out.println("La ressource à recevoir n'existe pas ou est mal orthographiée. Veuillez réessayer.");
                    continue; // Redemande une ressource valide
                }
    
                // Effectue l'échange
                player.exchangeRessources(resourceToTrade, resourceToReceive);
                validTrade = true;
                System.out.println("Échange effectué avec succès : " + resourceToTrade + " contre " + resourceToReceive);
    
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
