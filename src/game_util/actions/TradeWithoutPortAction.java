package game_util.actions;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import java.util.Scanner;

/**
 * action to trade without port
 */
public class TradeWithoutPortAction implements Actions {

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player) {
        return player.canPlayerTradeWithoutPort();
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
        // A vérifier
        if (canBeExecuted(player) && canBeExecutedAt(board, pos, player)) {  
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.println("Entrez le nom de la ressource que vous voulez échanger (quantité >= 3) : ");
                String resourceToTrade = scanner.nextLine().trim();
                
                System.out.println("Entrez le nom de la ressource que vous voulez recevoir : ");
                String resourceToReceive = scanner.nextLine().trim();
                
                player.exchangeRessources(resourceToTrade, resourceToReceive);
            }
        }
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Échanger sans port");
    }
}
