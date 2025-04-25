package play;

import java.util.Scanner;

import game.Demeter;
import game_util.Board;
import game_util.Player;

public class DemeterMain {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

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

            // Nommer les joueurs avant de lancer la partie
            demeter.namePlayers(nbPlayers);

            // Afficher le plateau de jeu généré
            Board board = demeter.getBoard();
            board.generateBoard();
            System.out.println("Voici le plateau de jeu : ");
            board.displayBoard();
            System.out.println("Le jeu commence !");
            demeter.startGame(sc);

            // Boucle principale du jeu
            while (demeter.isWinner() == null) {
                for (Player player : demeter.getPlayers()) {
                    demeter.playATurn(player);
                    demeter.calculateScore(player);
                    demeter.checkWinner();
                }
            }

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }
}