package play;

import game.Demeter;
import game_util.*;
import java.util.*;

public class DemeterConsoleMain {
    
    public static void main(String[] args) {

        try {
            // Vérifie si les arguments sont passés en ligne de commande
            if (args.length != 4) {
                throw new IllegalArgumentException("Usage : java -jar jar/demeter.jar <largeur> <longueur> <nombre de joueurs> <nombre de voleurs>");
            }

            int width, height, nbPlayers, nbThiefs;

            try {
                width = Integer.parseInt(args[0]);
                height = Integer.parseInt(args[1]);
                nbPlayers = Integer.parseInt(args[2]);
                nbThiefs = Integer.parseInt(args[3]);

                if (width <= 1 || height <= 1 || nbPlayers <= 1 || nbThiefs < 0) {
                    throw new IllegalArgumentException("Les arguments doivent être des entiers valides (largeur, longueur, joueurs > 1, voleurs >= 0).");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Les arguments doivent être des entiers valides.");
            }

            // Initialisation du jeu
            Demeter demeter = new Demeter(width, height, nbPlayers, nbThiefs);

            demeter.namePlayers(nbPlayers);

            System.out.println("Voici les règles du jeu : ");
            System.out.println("- Le but du jeu est d'atteindre 12 points.");
            System.out.println("- Les bâtiments rapportent 1 point pour une ferme et 2 points pour une exploitation.");
            System.out.println("- L'implantation sur des îles rapporte 1 point si un joueur est sur 2 îles différentes et 2 points si un joueur est sur 2 îles ou plus.");
            
            // Affiche le plateau de jeu généré
            Board board = demeter.getBoard();
            board.generateBoard();
            System.out.println("Voici le plateau de jeu : ");
            board.displayBoard();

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

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }

}