package play;

import game.Ares;
import game_util.Board;
import game_util.Player;
import java.util.*;

public class AresSansConsoleMain {
    
    public static void main(String[] args) {

        // Initialisation du jeu
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("\t\t┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
            System.out.println("\t\t┃       Bienvenue dans le jeu Arès !         ┃");
            System.out.println("\t\t┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");

            System.out.print("Entrez le nombre de joueurs : ");
            int nbPlayers = 0;
            do { 
                if (sc.hasNextInt()) {
                    nbPlayers = sc.nextInt();
                    if (nbPlayers <= 1) {
                        System.out.println("Nombre invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    }
                } else {
                    System.out.println("Entrée invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    sc.next(); // Consomme l'entrée invalide
                }
            } while (nbPlayers <= 1);

            System.out.print("Entrez la largeur du plateau : ");
            int width = 0;
            do { 
                if (sc.hasNextInt()) {
                    width = sc.nextInt();
                    if (width <= 1) {
                        System.out.println("Taille invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    }
                } else {
                    System.out.println("Entrée invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    sc.next(); // Consomme l'entrée invalide
                }
            } while (width <= 1);

            System.out.print("Entrez la longueur du plateau : ");
            int height = 0;
            do { 
                if (sc.hasNextInt()) {
                    height = sc.nextInt();
                    if (height <= 1) {
                        System.out.println("Taille invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    }
                } else {
                    System.out.println("Entrée invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    sc.next(); // Consomme l'entrée invalide
                }
            } while (height <= 1);
            
            Ares ares = new Ares(width, height, nbPlayers);

            ares.namePlayers(nbPlayers);

            // Affiche et défini l'objectif du jeu
            ares.setObjective(ares.getObjective());
            System.out.println("Voici l'objectif du jeu : ");
            System.out.println(ares.getObjective());
            
            // Affiche le plateau de jeu généré
            Board board = ares.getBoard();
            board.generateBoard();
            System.out.println("Voici le plateau de jeu : ");
            board.displayBoard();

            System.out.println("\t\t┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
            System.out.println("\t\t┃             Le jeu commence !              ┃");
            System.out.println("\t\t┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");

            ares.startGame();

            // Boucle principale du jeu
            while (ares.isWinner() == null) {
                for (Player player : ares.getPlayers()) {
                    ares.playATurn(player);
                    board.displayBoard();
                    ares.calculateScore(player);
                    ares.checkWinner();
                }
            }
            sc.close();

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }

}
