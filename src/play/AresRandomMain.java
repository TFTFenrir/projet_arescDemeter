package play;

import game.Game;
import game_util.Player;
import game_util.actions.Actions;
import game_util.Board;
import game_util.Position;
import listchooser.RandomListChooser;
import listchooser.ListChooser;

import java.util.ArrayList;
import java.util.List;

public class AresRandomMain {

    public static void main(String[] args) {
        try {
            // Initialisation des paramètres du jeu
            int width = 10; // Largeur du plateau
            int height = 10; // Hauteur du plateau
            int nbPlayers = 4; // Nombre de joueurs

            // Création de la partie
            Game game = new Game(width, height, nbPlayers);

            // Création des choix aléatoires
            ListChooser<Actions> randomActionChooser = new RandomListChooser<>();
            ListChooser<Position> randomPositionChooser = new RandomListChooser<>();

            // Nommer les joueurs automatiquement
            for (int i = 0; i < nbPlayers; i++) {
                game.getPlayers().get(i).setName("Joueur_" + (i + 1));
            }

            // Objectif
            System.out.println("Voici l'objectif du jeu : ");
            System.out.println(game.getObjective());

            // Plateau
            Board board = game.getBoard();
            board.generateBoard();
            System.out.println("Voici le plateau de jeu : ");
            board.displayBoard();

            System.out.println("\t\t┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
            System.out.println("\t\t┃             Le jeu commence !              ┃");
            System.out.println("\t\t┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");

            game.startGame();

            // Liste d'actions disponibles (exemple)
            List<Actions> actions = new ArrayList<>();
            actions.add(new Actions("Construire une armée"));
            actions.add(new Actions("Construire une ferme"));
            actions.add(new Actions("Explorer une région"));

            // Génération des positions disponibles
            List<Position> positions = new ArrayList<>();
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    positions.add(new Position(x, y));
                }
            }

            // Boucle principale du jeu
            while (game.isWinner() == null) {
                for (Player player : game.getPlayers()) {
                    System.out.println("\n### Tour de " + player.getName() + " ###");

                    // Récolte des ressources
                    player.harvest(board);

                    // Choix aléatoire d'une action
                    Actions action = randomActionChooser.choose("Choisissez une action aléatoire :", actions);
                    System.out.println(player.getName() + " choisit l'action : " + action);

                    // Choix aléatoire d'une position
                    Position randomPosition = randomPositionChooser.choose("Choisissez une position aléatoire :", positions);
                    System.out.println(player.getName() + " choisit la position : " + randomPosition);

                    // Exécute l'action avec ou sans position
                    action.execute(board, player, randomPosition);

                    // Affiche le plateau après l'action
                    board.displayBoard();

                    // Calcul du score du joueur
                    game.calculateScore(player);

                    // Vérifie si un joueur a gagné
                    game.checkWinner();
                    if (game.isWinner() != null) {
                        break;
                    }
                }
            }

            // Affiche le gagnant
            System.out.println("\n### Le gagnant est : " + game.isWinner().getName() + " ###");

        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }
    }
}