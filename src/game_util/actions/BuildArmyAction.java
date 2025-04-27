package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.terrestre.Terrestrial;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Action to build an army
 */
public class BuildArmyAction implements Actions {

    /**
     * check if the player can build an army
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player , Board board) {
        return player.hasResource(new Warrior(), Army.nbMinToBuildArmyWarrior) &&
               player.hasResource(new Wheat(), Army.nbMinToBuildArmyWheat) &&
               player.hasResource(new Wood(), Army.nbMinToBuildArmyWood) &&
               player.hasResource(new Sheep(), Army.nbMinToBuildArmySheep);
    }

    /**
     * verify if an army can be built with the resources of a player and at the specified position
     * @param board the board of the game
     * @param pos the position where the player wants to build the army
     * @param player the player who wants to build the army
     * @return boolean if the army can be built
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        Army army = new Army();
        return (board.getTile(pos) instanceof Terrestrial) && (board.getTile(pos).getOwner() == null || board.getTile(pos).getOwner() == player) &&
               (board.getTile(pos).getBuilding() == null) && army.canBuildArmyOnIsland(board, player, pos);
    }

    /**
     * build a camp
     * @param player the player who want to build the army
     * @param pos the position of the army
     * @return true if the army is built, else false
     */
    public void execute(Board board, Player player, Position pos) {
        Army army = new Army();
        Scanner scanner = new Scanner(System.in);
        
        // Vérifie si le joueur a les ressources nécessaires pour construire une armée
    if (!canBeExecuted(player, board)) {
        System.out.println("Vous n'avez pas les ressources nécessaires pour construire une armée ");
        scanner.close(); // Ensure scanner is closed before returning
        return;
    }

        boolean validPosition = false;

        // Boucle pour redemander une position valide
        do {
            if (canBeExecutedAt(board, pos, player)) {
                validPosition = true; // La position est valide
            } else {
                System.out.println("La position " + pos + " n'est pas valide pour construire une armée.");
                System.out.println("Veuillez entrer une nouvelle position (ligne, colonne) : ");
                try {
                    int x = scanner.nextInt();
                    int y = scanner.nextInt();
                    pos = new Position(x, y);
                } catch (InputMismatchException e) {
                    System.out.println("Entrée invalide. Veuillez entrer des coordonnées valides (entiers).");
                    scanner.nextLine(); // Consomme l'entrée invalide
                }
            }
        } while (!validPosition);

        // Si la position est valide, construit l'armée
        player.removeResource(new Wood(), Army.nbMinToBuildArmyWood);
        player.removeResource(new Wheat(), Army.nbMinToBuildArmyWheat);
        player.removeResource(new Sheep(), Army.nbMinToBuildArmySheep);
        player.removeResource(new Warrior(), Army.nbMinToBuildArmyWarrior);
        board.setTileOwner(pos, player); // Définit le propriétaire de la tuile
        board.setTileBuilding(pos, army); // Place l'armée sur la tuile
        player.addBuilding(army, 1);
        System.out.println(player.getName() + " a construit une armée à la position " + pos);
        scanner.close(); // Ferme le scanner
    }

    /**
     * Display the action
     */
    public String toString() {
        return ("Construire une armée (1 Warrior, 1 Wood, 1 Sheep, 1 Wheat)");
    }

}
