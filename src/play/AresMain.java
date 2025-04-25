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
            System.out.println("-------------------------");
            System.out.println("Bienvenue dans Ares !");
            System.out.println("-------------------------");

            System.out.println("Entrez le nombre de joueurs : ");
            int nbPlayers = sc.nextInt();

            System.out.println("Entrez la taille du plateau : ");
            int size = sc.nextInt();

            Ares ares = new Ares(size, nbPlayers);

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
            while (ares.isWinner() == null) {
                for (Player player : ares.getPlayers()) {
                    ares.playATurn(player);
                    ares.calculateScore(player);
                    ares.checkWinner();
                }
            }

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }

}
