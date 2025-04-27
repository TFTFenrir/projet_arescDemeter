package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.aquatique.Sea;
import java.util.InputMismatchException;
import java.util.Scanner;
import game_util.tile.terrestre.*;

/**
 * action to build a farm
 */
public class BuildFarmAction implements Actions {


    public static final int nbMinOreToBuildFarm = 1;
    public static final int nbMinWoodToBuildFarm = 1;
    /**
     * verify if the player can build a farm with his resources and at the specified position
     * @param board the board of the game
     * @param pos the position where the player wants to build the farm
     * @param player the player who wants to build the farm
     * @return boolean if the farm can be built
     */
    public boolean canBeExecuted(Player player, Board board) {
        return player.hasResource(new Ore(), nbMinOreToBuildFarm) && 
               player.hasResource(new Wood(), nbMinWoodToBuildFarm);
    }

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        Farm farm = new Farm();
        return (board.getTile(pos) instanceof Terrestrial && board.getTile(pos).getOwner() == null && farm.canBuildFarmOnIsland(board, player, pos));
    }

    /**
     * build a farm
     * @param player the player who want to build the farm
     * @param pos the position of the farm
     */
    public void execute(Board board, Player player, Position pos) {
    Farm farm = new Farm();
    Scanner scanner = new Scanner(System.in);

    // Vérifie si le joueur a les ressources nécessaires pour construire une ferme
    if (!canBeExecuted(player, board)) {
        System.out.println("Vous n'avez pas les ressources nécessaires pour construire une ferme.");
        scanner.close();
        return;
    }

    boolean validPosition = false;

    // Boucle pour redemander une position valide
    do {
        if (canBeExecutedAt(board, pos, player)) {
            validPosition = true; // La position est valide
        } else {
            System.out.println("La position " + pos + " n'est pas valide pour construire une ferme.");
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

    // Si la position est valide, construit la ferme
    player.removeResource(new Wood(), 1);
    player.removeResource(new Ore(), 1);
    board.setTileOwner(pos, player); // Définit le propriétaire de la tuile
    board.setTileBuilding(pos, farm); // Place la ferme sur la tuile
    player.addBuilding(farm, 1);
    System.out.println(player.getName() + " a construit une ferme à la position " + pos);
    scanner.close(); // Ferme le scanner
}

    /**
     * display the action
     */
    public String toString() {
        return ("Construire une ferme (1 Wood, 1 Ore)");
    }
}
