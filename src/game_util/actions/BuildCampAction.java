package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * action to build a camp
 */
public class BuildCampAction implements Actions {

    /**
     * verify if the player can build a camp with his resources
     * @param player the player who wants to build the camp
     * @return boolean if the camp can be built with the resources of the player
     */
    public boolean canBeExecuted(Player player, Board board) {
        Map<Building, Integer> batiments = player.getAllBuildings();
        boolean hasArmy = batiments.entrySet().stream()
                                   .anyMatch(entry -> entry.getKey() instanceof Army);

        boolean hasEnoughWood = player.hasResource(new Wood(), Camp.nbMinToBuildCampWood);
        boolean hasEnoughOre = player.hasResource(new Ore(), Camp.nbMinToBuildCampOre);

        return hasEnoughOre && hasEnoughWood && hasArmy;
    }

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        return board.getTile(pos).getBuilding() instanceof Army && board.getTile(pos).getOwner().getName().equals(player.getName());
    }

    /**
     * build a camp
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
    Camp camp = new Camp();
    Army army = new Army();

    // Récupère toutes les positions valides où un camp peut être construit
    List<Position> validPositions = new ArrayList<>();
    for (int x = 0; x < board.getWidth(); x++) {
        for (int y = 0; y < board.getHeight(); y++) {
            Position currentPos = new Position(x, y);
            if (canBeExecutedAt(board, currentPos, player)) {
                validPositions.add(currentPos);
            }
        }
    }

    // Si aucune position valide n'est trouvée
    if (validPositions.isEmpty()) {
        System.out.println("Aucune position valide pour construire un camp.");
        return;
    }

    // Affiche les positions valides
    System.out.println("Voici les positions où vous pouvez construire un camp :");
    for (int i = 0; i < validPositions.size(); i++) {
        System.out.println(i + " : " + validPositions.get(i));
    }

    // Demande au joueur de choisir une position
    Scanner scanner = new Scanner(System.in);
    Position chosenPosition = null;
    while (true) {
        try {
            System.out.print("Entrez le numéro de la position où vous voulez construire un camp : ");
            int choice = scanner.nextInt();
            if (choice >= 0 && choice < validPositions.size()) {
                chosenPosition = validPositions.get(choice);
                break;
            } else {
                System.out.println("Numéro invalide. Veuillez entrer un numéro valide.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrée invalide. Veuillez entrer un numéro.");
            scanner.nextLine(); // Consomme l'entrée invalide
        }
    }

    // Vérifie si le joueur peut construire un camp à la position choisie
    if (canBeExecuted(player, board) && canBeExecutedAt(board, chosenPosition, player)) {
        player.removeResource(new Wood(), Camp.nbMinToBuildCampWood);
        player.removeResource(new Ore(), Camp.nbMinToBuildCampOre);
        player.addBuilding(camp, 1);
        board.setTileBuilding(chosenPosition, camp);
        player.removeBuilding(army, 1);
        System.out.println(player.getName() + " a amélioré son armée en camp à la position " + chosenPosition);
    } else {
        System.out.println("Impossible d'améliorer l'armée en camp à la position " + chosenPosition);
    }
}

    /**
     * display the action
     */
    public String toString() {
        return ("Construire un camp (2 Wood, 3 Ore)");
    }
}
