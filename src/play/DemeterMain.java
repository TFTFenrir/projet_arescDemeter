package play;

import game.Demeter;
import game_util.Board;
import game_util.Player;
import java.util.Scanner;

public class DemeterMain {

    public static void main(String[] args) {
        
        // Initialisation du jeu
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("\t\t┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
            System.out.println("\t\t┃      Bienvenue dans le jeu Demeter !       ┃");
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

            System.out.print("Entrez la longeur du plateau : ");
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
            System.out.print("Entrez la largeur du plateau : ");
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

            System.out.println("Entrez le nombre de voleurs : ");
            int nbThieves = 0;
            do { 
                if (sc.hasNextInt()) {
                    nbThieves = sc.nextInt();
                    if (nbThieves < 1) {
                        System.out.println("Taille invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    }
                } else {
                    System.out.println("Entrée invalide. Veuillez entrer un entier strictement supérieur à 1.");
                    sc.next(); // Consomme l'entrée invalide
                }
            } while (nbThieves < 1);


        // Création de la partie (Demeter a son propre Scanner)
        Demeter demeter = new Demeter(width, height, nbPlayers, nbThieves);

        demeter.namePlayers(nbPlayers);

        // Affiche le plateau de jeu généré
        Board board = demeter.getBoard();
        board.generateBoard();
        System.out.println("Voici le plateau de jeu : ");
        board.displayBoard();

        demeter.displayObjective();

        System.out.println("\t\t┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
        System.out.println("\t\t┃             Le jeu commence !              ┃");
        System.out.println("\t\t┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");

        demeter.startGame();

        // Boucle principale du jeu
        while (demeter.isWinner() == null) {
            for (Player player : demeter.getPlayers()) {
                demeter.playATurn(player);
                board.displayBoard();
                demeter.calculateScore(player);
                demeter.checkWinner();
            }
        }
        sc.close();

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }
}