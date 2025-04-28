package game_util.actions;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Sheep;
import game_util.resource.Thief;
import game_util.resource.Wheat;
import game_util.resource.Wood;
import java.util.Map;
import java.util.Scanner;

/**
 * action to play a thief
 */
public class PlayThiefAction implements Actions{

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true in all case, because we already have the thief so we can
     * play the thief
     */
    public boolean canBeExecuted(Player player, Board board) {
        for (Map.Entry<Resource, Integer> entry : player.getAllResources().entrySet()){
            if (entry.getKey() instanceof Thief){
                return true; // Return True if one of the resources is a thief
            }
        }
        return false; // Return false if none of the player's resources are thiefs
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
     * uses a thief to steal a resource from other players
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        Resource resource = null;
        String resourceToSteal = null;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quelle ressource voulez-vous voler ? (Options: Ore, Wood, Wheat)");
        while (true) {
            resourceToSteal = scanner.nextLine().trim();
    
            switch (resourceToSteal.toLowerCase()) {
                case "ore":
                    resource = new Ore();
                    break;
                case "wood":
                    resource = new Wood();
                    break;
                case "wheat":
                    resource = new Wheat();
                    break;
                case "sheep":
                    resource = new Sheep();
                    break;

                default:
                    System.out.println("Ressource invalide. Veuillez entrer une ressource valide (Ore, Wood, Wheat, Sheep).\n");
                    continue;
            }
            break;
        }
    
        int stolenCount = 0;
        if (player != null && resource != null) {
            for (Player otherPlayer : board.getPlayers()) {
                if (!otherPlayer.equals(player)) {
                    Map<Resource, Integer> resources = otherPlayer.getAllResources();
                    for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
                        if (resource.getName().equals(entry.getKey().getName()) && entry.getValue() >= 1) {
                            otherPlayer.removeResource(resource, 1);
                            stolenCount++;
                            break; // vole 1 ressource par joueur au maximum
                        }
                    }
                }
            }
    
            if (stolenCount > 0) {
                player.addResource(resource, stolenCount);
                System.out.println("Vous avez volé " + stolenCount + " " + resourceToSteal + "(s).");
            } else {
                System.out.println("Aucune ressource volée.");
            }
        }
        if (player.getAllResources().getOrDefault(new Thief(), 0) > 0) {
            player.removeResource(new Thief(), 1);
            System.out.println("Vous avez volé " + stolenCount + " " + resourceToSteal + "(s).\n");
        }
    }

    /**
     * display the action
     * @return the action
     */
    public String toString() {
        return ("Jouer un voleur");
    }
    
}
