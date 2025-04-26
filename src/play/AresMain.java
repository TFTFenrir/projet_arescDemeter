package play;

import game.Ares;
import game_util.Board;
import game_util.Player;
import java.util.*;

public class AresMain {
    
    public static void main(String[] args) {

        // Initialisation du jeu
        try (Scanner sc = new Scanner(System.in)) {
            
            /**
             * appeler le début de la méthode startGame() ci dessus pour initialiser un jeu Ares
             * conforme à ce qu'à demander l'utilisateur car on ne peut pas appeler ares.startGame() sinon
             * (ne sait pas ce qu'est ares)
             */

            boolean isFinished = false;
            System.out.println("-------------------------");
            System.out.println("Bienvenue dans Ares !");
            System.out.println("-------------------------");

            System.out.println("Entrez le nombre de joueurs : ");
            int nbPlayers = 0;
            do { 
                if (sc.hasNextInt()) {
                    nbPlayers = sc.nextInt();
                    if (nbPlayers <= 0) {
                        System.out.println("Nombre Invalide. Veuillez entrer un nombre entier positif.");
                    }
                } else {
                    System.out.println("Nombre Invalide. Veuillez entrer un nombre entier positif.");
                    sc.next(); 
                }
            } while (nbPlayers <= 1);
            

            System.out.println("Entrez la taille du plateau : ");
            int size = 0;
            do { 
                if (sc.hasNextInt()) {
                    size = sc.nextInt();
                    if (size <= 0) {
                        System.out.println("Taille Invalide. Veuillez entrer un nombre entier positif.");
                    }
                } else {
                    System.out.println("Taille Invalide. Veuillez entrer un nombre entier positif.");
                    sc.next(); 
                }
            } while (size <= 1);
            

            Ares ares = new Ares(size, nbPlayers);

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
            System.out.println("Le jeu commence !");
            ares.startGame();

            // Boucle principale du jeu
            while (!isFinished) {
                for (Player player : ares.getPlayers()) {
                    ares.playATurn(player);
                    ares.calculateScore(player);
                    ares.checkWinner();
                    if(ares.isWinner() != null) {
                        isFinished = true;
                        break;
                    }
                }
            }
            sc.close();

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }

}
