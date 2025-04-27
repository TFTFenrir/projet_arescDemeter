package game_util.actions;
import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.building.*;
import game_util.resource.Warrior;
import game_util.tile.Tile;
import java.util.Scanner;

/**
 * class to represent the action of putting a warrior in an army or in a camp
 */
public class PutWarriorInArmyOrInACampAction implements Actions {

    /**
     * attributes of the class
     */
    private static final int nbMinWarriorToHaveForAdding = 1;
    private static final int nbMaxWarriorInArmy = 5;

    /**
     * check if the player can put a warrior in the camp/army at a position given
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player, Board board) {
        return player.getWarriorCount() >= nbMinWarriorToHaveForAdding && (player.hasBuilding(new Army()) || player.hasBuilding(new Camp()));
    }

    /**
     * check if the action is possible
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true in all case, because the action don't need a position to be done
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        Tile tile = board.getTile(pos);

        // Vérifie si la tuile est valide et contient un bâtiment (armée ou camp)
        if (tile == null || tile.getBuilding() == null || (!(tile.getBuilding() instanceof Army) && !(tile.getBuilding() instanceof Camp))) {
            System.out.println("La position spécifiée est invalide ou ne contient pas une armée ou un camp.");
            return false; // La position est invalide ou ne contient pas un bâtiment approprié
        }

        // Vérifie si le bâtiment est une armée et si elle n'a pas atteint son maximum de guerriers
        if (tile.getBuilding() instanceof Army) {
            Army army = (Army) tile.getBuilding();
            if (army.getNbWarrior() >= nbMaxWarriorInArmy) {
                System.out.println("L'armée à cette position a déjà atteint le nombre maximum de guerriers (" + nbMaxWarriorInArmy + ").");
                return false; // L'armée est pleine
            }
        }

        // Si c'est un camp, aucune limite de guerriers n'est spécifiée, donc l'action est possible
        return true;
    }

    /**
     * Add a warrior
     * @param board the board of the game
     * @param player the player who want to build the army
     * @param pos the position of the army
     * @return true if the army is built, else false
     */   
    public void execute(Board board, Player player, Position pos) {
        Tile tile;
        Scanner sc = new Scanner(System.in); // Scanner pour demander une nouvelle position
        boolean warriorRemoved = false; // Indique si un guerrier a été retiré des ressources du joueur
        
        try {
            // Demande au joueur de fournir une position valide
            do {
            tile = board.getTile(pos);
        
            if (tile == null || tile.getBuilding() == null) {
                System.out.println("La position est invalide ou ne contient pas un bâtiment. Veuillez entrer une position valide.");
                System.out.print("Entrez une nouvelle position (ligne, colonne) : ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                pos = new Position(x, y); // Met à jour la position
                continue;
            }
        
            // Vérifie si le joueur est le propriétaire du bâtiment
            if (tile.getOwner() != player) {
                System.out.println("Le joueur n'est pas le propriétaire du bâtiment. Veuillez entrer une position valide.");
                System.out.print("Entrez une nouvelle position (ligne, colonne) : ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                pos = new Position(x, y); // Met à jour la position
                continue;
            }
        
            // Vérifie si le bâtiment est une armée
            if (tile.getBuilding() instanceof Army) {
                Army army = (Army) tile.getBuilding();
            
                System.out.println("L'armée est à la position " + pos);
            
                // Vérifie si l'armée a atteint le nombre maximum de guerriers
                if (army.getNbWarrior() >= nbMaxWarriorInArmy) {
                    System.out.println("L'armée a déjà atteint le nombre maximum de guerriers (" + nbMaxWarriorInArmy + ").");
                    return; // Quitte la méthode si l'armée est pleine
                }
            
                // Vérifie si le joueur a suffisamment de guerriers
                if (!warriorRemoved && player.hasResource(new Warrior(), 1)) {
                    player.removeResource(new Warrior(), 1); // Retire un guerrier des ressources du joueur
                    warriorRemoved = true; // Marque qu'un guerrier a été retiré
                }
                
                if (warriorRemoved) {
                    army.addWarrior(1); // Ajoute un guerrier à l'armée
                    System.out.println("Un guerrier a été ajouté à l'armée à la position " + pos);
                    System.out.println("Il y a maintenant " + army.getNbWarrior() + " guerriers dans l'armée.");
                    break; // Quitte la boucle après une exécution réussie
                } else {
                    System.out.println("Le joueur n'a pas assez de guerriers pour effectuer cette action.");
                    return; // Quitte la méthode si le joueur n'a pas assez de guerriers
                }
            }
            // Vérifie si le bâtiment est un camp
            else if (tile.getBuilding() instanceof Camp) {
                Camp camp = (Camp) tile.getBuilding();
            
                System.out.println("Le camp est à la position " + pos);
            
                // Vérifie si le joueur a suffisamment de guerriers
                if (!warriorRemoved && player.hasResource(new Warrior(), 1)) {
                    player.removeResource(new Warrior(), 1); // Retire un guerrier des ressources du joueur
                    warriorRemoved = true; // Marque qu'un guerrier a été retiré
                }
                
                if (warriorRemoved) {
                    camp.addWarrior(1); // Ajoute un guerrier au camp
                    System.out.println("Un guerrier a été ajouté au camp à la position " + pos);
                    System.out.println("Il y a maintenant " + camp.getNbWarrior() + " guerriers dans le camp.");
                    break; // Quitte la boucle après une exécution réussie
                } else {
                    System.out.println("Le joueur n'a pas assez de guerriers pour effectuer cette action.");
                    return; // Quitte la méthode si le joueur n'a pas assez de guerriers
                }
            }
            // Si le bâtiment n'est ni une armée ni un camp
            else {
                System.out.println("La position ne contient ni une armée ni un camp. Veuillez entrer une position valide.");
                player.addResource(new Warrior(), 1); // Récupère le guerrier retiré
                System.out.print("Entrez une nouvelle position (ligne, colonne) : ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                pos = new Position(x, y); // Met à jour la position
                }
            } while (true); // Continue tant qu'une position valide n'est pas fournie
        } finally {
            sc.close(); // Ferme le scanner après utilisation
        }
    } // Close the method block properly

    /**
     * display the action
     */
    public String toString() {
        return ("Mettre un warrior dans une armée ou dans un camp");
    }

}
