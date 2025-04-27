package play;

import game.Ares;
import game_util.*;
import java.util.*;

public class AresConsoleMain {
    
    public static void main(String[] args) {

        try {
            // Vérifie si les arguments sont passés en ligne de commande
            if (args.length != 3) {
                throw new IllegalArgumentException("Usage : java -jar jar/ares.jar <largeur> <longueur> <nombre de joueurs>");
            }

            int width, height, nbPlayers;

            try {
                width = Integer.parseInt(args[0]);
                height = Integer.parseInt(args[1]);
                nbPlayers = Integer.parseInt(args[2]);

                if (width <= 1 || height <= 1 || nbPlayers <= 1) {
                    throw new IllegalArgumentException("Les arguments doivent être des entiers strictement supérieurs à 1.");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Les arguments doivent être des entiers valides.");
            }

            // Initialisation du jeu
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

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }

}