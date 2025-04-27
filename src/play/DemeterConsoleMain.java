package play;

import game.Demeter;
import game_util.Board;
import game_util.Player;

public class DemeterConsoleMain {

    public static void main(String[] args) {
        try {
            // Vérifie si les arguments sont passés en ligne de commande
            if (args.length != 4) {
                throw new IllegalArgumentException("Usage : java -jar jar/demeter.jar <longueur> <largeur> <nombre de joueurs> <nombre de voleurs>");
            }

            int width, height, nbPlayers, nbThieves;

            try {
                width = Integer.parseInt(args[0]);
                height = Integer.parseInt(args[1]);
                nbPlayers = Integer.parseInt(args[2]);
                nbThieves = Integer.parseInt(args[3]);

                if (width <= 1 || height <= 1 || nbPlayers <= 1 || nbThieves < 1) {
                    throw new IllegalArgumentException("Les arguments doivent être des entiers strictement supérieurs à 1.");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Les arguments doivent être des entiers valides.");
            }

            // Création de la partie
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

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }
}