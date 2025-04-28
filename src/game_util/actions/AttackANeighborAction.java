package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.SecretWeapon;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * class to represent the action of attacking a neighbor
 */
public class AttackANeighborAction implements Actions {

    /**
     * check if the player can attack a neighbor
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player, Board board) {
        boolean hasCamp = player.hasBuilding(new Camp());
        boolean hasArmy = player.hasBuilding(new Army());
        if (!(hasCamp) && !(hasArmy)) {

            return false;
        }
        List<Position> position = board.getTilesByOwner(player);
        for (Position pos : position) {
            int range = 0;
            if (board.getTile(pos).getBuilding() instanceof Army) {
                range = board.getHeight() > board.getWidth() ? (int) (board.getHeight() * 0.1) : (int) (board.getWidth() * 0.1);
            } else if (board.getTile(pos).getBuilding() instanceof Camp) {
                range = board.getHeight() > board.getWidth() ? (int) (board.getHeight() * 0.2) : (int) (board.getWidth() * 0.2);
            }
            if (range == 0) {
                range = 1;
            }
            for (Position neighbor : board.getNeighborsWithinRange(pos, range)) {
                if (neighbor.getX() < 0 || neighbor.getX() >= board.getWidth() ||
                    neighbor.getY() < 0 || neighbor.getY() >= board.getHeight()) {
                    continue; // Ignore les positions hors limites
                }
                if (board.getTile(neighbor) != null &&
                    board.getTile(neighbor).getOwner() != player &&
                    (board.getTile(neighbor).getBuilding() instanceof Army ||
                     board.getTile(neighbor).getBuilding() instanceof Camp)) {
                    return true;
                }
        }
        }
        return false;
    }

    /**
    * Check if the player can do the action at a position given
    * @param board the board of the game
    * @param pos the position where the action will be done
    * @param player the player who wants to do the action
    * @return true if the player can do the action, false otherwise
    */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        if (board.getTile(pos) == null) {
            System.out.println("La position spécifiée est invalide (aucune tuile à cette position).");
            return false;
        }
        if (board.getTile(pos).getOwner() != player) {
            System.out.println("Vous ne pouvez attaquer qu'à partir de votre propre camp ou armée.");
            return false;
        }
        if (!(board.getTile(pos).getBuilding() instanceof Army) && !(board.getTile(pos).getBuilding() instanceof Camp)) {
            System.out.println("La tuile spécifiée ne contient ni une armée ni un camp.");
            return false;
        }

        int range = 0;
        if (board.getTile(pos).getBuilding() instanceof Army) {
            range = board.getHeight() > board.getWidth() ? (int) (board.getHeight() * 0.1) : (int) (board.getWidth() * 0.1);
        } else if (board.getTile(pos).getBuilding() instanceof Camp) {
            range = board.getHeight() > board.getWidth() ? (int) (board.getHeight() * 0.2) : (int) (board.getWidth() * 0.2);
        }
        if (range == 0) {
            range = 1;
        }

        boolean hasValidNeighbor = false;
        for (Position neighbor : board.getNeighborsWithinRange(pos, range)) {
            if (neighbor.getX() < 0 || neighbor.getX() >= board.getWidth() ||
                neighbor.getY() < 0 || neighbor.getY() >= board.getHeight()) {
                continue; // Ignore les positions hors limites
            }
            if (board.getTile(neighbor) != null &&
                board.getTile(neighbor).getOwner() != player &&
                (board.getTile(neighbor).getBuilding() instanceof Army ||
                 board.getTile(neighbor).getBuilding() instanceof Camp)) {
                hasValidNeighbor = true;
                break;
            }
        }

        if (!hasValidNeighbor) {
            System.out.println("Aucun voisin valide à attaquer dans la portée spécifiée.");
            return false;
        }

        return true;
    } 

    /**
    * do the action, what is build something on the board
    * @param board the board of the game
    * @param player the player who wants to do the action
    * @param pos the position where the action will be done
    */
    public void execute(Board board, Player player, Position pos) {
        if (canBeExecuted(player, board) && canBeExecutedAt(board, pos, player)) {
            // Récupère l'entité attaquante (Army ou Camp)
            Building attackingBuilding = board.getTile(pos).getBuilding();
            int attackingWarriors = 0;
    
            // Vérifie si l'entité attaquante est une Army
            if (attackingBuilding instanceof Army) {
                attackingWarriors = ((Army) attackingBuilding).getNbWarrior();
            } else if (attackingBuilding instanceof Camp) {
                attackingWarriors = ((Camp) attackingBuilding).getNbWarrior(); // Supposons que Camp ait un nbWarrior aussi
            }
    
            // Définit la portée de l'attaque
            int range = (int) (board.getWidth() * 0.4) < 1 ? 1 : (int) (board.getWidth() * 0.4);
    
            // Récupère les positions des voisins valides dans la portée
            List<Position> validTargets = new ArrayList<>();
            for (Position neighbor : board.getNeighborsWithinRange(pos, range)) {
                if (board.getTile(neighbor) != null 
                    && board.getTile(neighbor).getBuilding() != null
                    && (board.getTile(neighbor).getBuilding() instanceof Army || board.getTile(neighbor).getBuilding() instanceof Camp)
                    && board.getTile(neighbor).getOwner() != player) {
                    validTargets.add(neighbor);
                }
            }
    
            if (validTargets.isEmpty()) {
                System.out.println("Aucun voisin valide à attaquer.");
                return;
            }
    
            // Affiche les positions valides et demande au joueur de choisir
            System.out.println("Voici les positions des voisins valides à attaquer :");
            for (int i = 0; i < validTargets.size(); i++) {
                System.out.println(i + " : " + validTargets.get(i));
            }
    
            // Demande à l'utilisateur de sélectionner une position
            Scanner scanner = new Scanner(System.in);
            Position targetPosition = null;
            while (true) {
                try {
                    System.out.print("Entrez le numéro de la position que vous voulez attaquer : ");
                    int choice = scanner.nextInt();
                    if (choice >= 0 && choice < validTargets.size()) {
                        targetPosition = validTargets.get(choice);
                        break;
                    } else {
                        System.out.println("Numéro invalide. Veuillez entrer un numéro valide.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrée invalide. Veuillez entrer un numéro.");
                    scanner.nextLine(); // Consomme l'entrée invalide
                }
            }
    
            // Récupère l'entité défensive (Army ou Camp)
            Building defendingBuilding = board.getTile(targetPosition).getBuilding();
            int defendingWarriors = 0;
    
            if (defendingBuilding instanceof Army) {
                defendingWarriors = ((Army) defendingBuilding).getNbWarrior();
            } else if (defendingBuilding instanceof Camp) {
                defendingWarriors = ((Camp) defendingBuilding).getNbWarrior(); // Supposons que Camp ait un nbWarrior aussi
            }
    
            // Détermine le nombre de dés pour l'attaque et la défense
            int attackingDice = attackingWarriors <= 3 ? 1 : (attackingWarriors <= 7 ? 2 : 3);
            int defendingDice = defendingWarriors <= 3 ? 1 : (defendingWarriors <= 7 ? 2 : 3);
    
            // Vérifie si le joueur veut utiliser une arme secrète
            if (player.hasResource(new SecretWeapon(), 1)) {
                System.out.println("Vous avez une arme secrète. Voulez-vous l'utiliser pour lancer un dé supplémentaire ? (oui/non)");
                scanner.nextLine(); // Consomme la ligne précédente
                String response = scanner.nextLine().trim().toLowerCase();
                if (response.equals("oui")) {
                    attackingDice++; // Ajoute un dé supplémentaire
                    player.removeResource(new SecretWeapon(), 1); // Retire l'arme secrète du stock
                    System.out.println("Vous avez utilisé une arme secrète. Vous lancez un dé supplémentaire !");
                }
            }
    
            // Lance les dés pour l'attaque et la défense
            int attackingSum = 0;
            int defendingSum = 0;
    
            for (int i = 0; i < attackingDice; i++) {
                attackingSum += (int) (Math.random() * 6) + 1;
            }
    
            for (int i = 0; i < defendingDice; i++) {
                defendingSum += (int) (Math.random() * 6) + 1;
            }
    
            System.out.println("Attaque : " + attackingSum + " (avec " + attackingDice + " dés)");
            System.out.println("Défense : " + defendingSum + " (avec " + defendingDice + " dés)");
    
            // Résultat de l'attaque
            if (attackingSum > defendingSum) {
                System.out.println("L'attaque réussit !");
                if (defendingBuilding instanceof Army) {
                    ((Army) defendingBuilding).removeWarrior(1);
                    System.out.println("Guerriers restants dans l'armée défensive : " + ((Army) defendingBuilding).getNbWarrior());
                } else if (defendingBuilding instanceof Camp) {
                    ((Camp) defendingBuilding).removeWarrior(1); // Supposons qu'on retire un guerrier du camp
                    System.out.println("Guerriers restants dans le camp défensif : " + ((Camp) defendingBuilding).getNbWarrior());
                }
                
                defendingWarriors = defendingBuilding instanceof Army ? ((Army) defendingBuilding).getNbWarrior() : ((Camp) defendingBuilding).getNbWarrior();

                if (defendingWarriors <= 0) {
                    board.getTile(targetPosition).setBuilding(null);
                    board.getTile(targetPosition).setOwner(null);
                    System.out.println("L'armée ou le camp défensif a été détruit !");
                }
            } else {
                System.out.println("La défense tient bon !");
                if (attackingBuilding instanceof Army) {
                    ((Army) attackingBuilding).removeWarrior(1);
                    System.out.println("Guerriers restants dans l'armée attaquante : " + ((Army) attackingBuilding).getNbWarrior());
                } else if (attackingBuilding instanceof Camp) {
                    ((Camp) attackingBuilding).removeWarrior(1); // Supposons qu'on retire un guerrier du camp
                    System.out.println("Guerriers restants dans le camp attaquant : " + ((Camp) attackingBuilding).getNbWarrior());
                }
                
                attackingWarriors = attackingBuilding instanceof Army ? ((Army) attackingBuilding).getNbWarrior() : ((Camp) attackingBuilding).getNbWarrior();

                if (attackingWarriors <= 0) {
                    board.getTile(pos).setBuilding(null);
                    board.getTile(pos).setOwner(null);
                    System.out.println("L'armée ou le camp attaquant a été détruit !");
                }
            }
        } else {
            System.out.println("L'attaque ne peut pas être exécutée.");
        }
    }
    
    /**
     * display the action
     * @return the action
     */
    public String toString() {
        return "Attaquer un voisin";
    }
    
}
