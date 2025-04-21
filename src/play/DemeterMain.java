package play;

import java.util.Scanner;

import game.Demeter;
import game_util.Board;
import game_util.Player;

public class DemeterMain {

    public static void main(String[] args) {
        // Initialisation du jeu
        try (Scanner sc = new Scanner(System.in)) {

        /**
         * appeler le début de la méthode startGame() ci dessus pour initialiser un jeu Demeter
         * conforme à ce qu'à demander l'utilisateur car on ne peut pas appeler demeter.startGame() sinon
         * (ne sait pas ce qu'est demeter)
         */
            
            System.out.println("-------------------------");
            System.out.println("Bienvenue dans Demeter !");
            System.out.println("-------------------------");


            System.out.println("Entrez le nombre de joueurs : ");
            int nbPlayers = sc.nextInt();

            System.out.println("Entrez le nombre de voleurs : ");
            int nbThieves = sc.nextInt();

            System.out.println("Entrez la taille du plateau : ");
            int size = sc.nextInt();

            Demeter demeter = new Demeter(size, nbPlayers, nbThieves);


            Player[] players = demeter.namePlayers(nbPlayers);
            
            Board board = new Board(size);
            board.generateBoard();

            System.out.println("Voici le plateau de jeu : ");
            board.displayBoard();

            /**
             * Début de la partie
             */
            System.out.println("Le jeu commence !");
            demeter.startGame();

            
        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
        // Demeter demeter = new Demeter(5, 2, 4); // Taille du plateau : 5x5, 2 joueurs, 4 voleurs
        // demeter.startGame();
        

        // // Boucle principale du jeu
        // while (demeter.isWinner() == null) {
        //     for (Player player : demeter.getPlayers()) {
        //         // Jouer un tour pour chaque joueur
        //         demeter.playATurn(player);
        //         // Calculer le score du joueur
        //         demeter.calculateScore(player);
        //         // Vérifier si un joueur a gagné
        //         demeter.checkWinner();
        //     }
        // }
    }
}
