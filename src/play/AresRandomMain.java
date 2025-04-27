// package play;

// import game.Ares;
// import game_util.Player;
// import game_util.Position;
// import game_util.actions.Actions;
// import listchooser.src.listchooser.RandomListChooser;

// import java.util.Arrays;
// import java.util.List;

// public class AresRandomMain {

//     public static void main(String[] args) {
//         // Initialisation du jeu
//         int width = 10; // largeur du plateau
//         int height = 10; // hauteur du plateau
//         int nbPlayers = 2; // nombre de joueurs
//         Ares game = new Ares(width, height, nbPlayers);

//         // Initialisation des joueurs
//         for (int i = 0; i < nbPlayers; i++) {
//             Player player = new Player("Player " + (i + 1));
//             game.getPlayers().add(player);
//         }

//         // Génération du plateau
//         game.getBoard().generateBoard();
//         game.getBoard().displayBoard();

//         // Début du jeu
//         game.startGame();

//         // Boucle principale du jeu
//         while (game.isWinner() == null) {
//             for (Player player : game.getPlayers()) {
//                 System.out.println("\n### Tour de " + player.getName() + " ###");

//                 // Récolte des ressources
//                 player.harvest(game.getBoard());
//                 player.showRessources();

//                 // Affichage des actions possibles
//                 game.displayActions(player);

//                 // Choix aléatoire d'une action
//                 RandomListChooser<Actions> actionChooser = new RandomListChooser<>();
//                 Actions[] availableActions = game.getActions();
//                 List<Actions> actionList = Arrays.asList(availableActions);
//                 Actions chosenAction = actionChooser.choose("Choisissez une action aléatoire :", actionList);
//                 if (chosenAction == null) continue;

//                 // Exécution de l'action
//                 if (chosenAction.canBeExecuted(player, game.getBoard())) {
//                     if (chosenAction.canBeExecutedAt(game.getBoard(), null, player)) {
//                         // Si l'action nécessite une position
//                         RandomListChooser<Position> positionChooser = new RandomListChooser<>();
//                         List<Position> validPositions = game.getBoard().getTilesByOwner(player);

//                         // Vérification si des positions valides existent
//                         if (validPositions.isEmpty()) {
//                             System.out.println("Aucune position valide disponible pour cette action.");
//                             continue;
//                         }

//                         Position chosenPosition = positionChooser.choose("Choisissez une position aléatoire :", validPositions);
//                         if (chosenPosition != null) {
//                             chosenAction.execute(game.getBoard(), player, chosenPosition);
//                         } else {
//                             System.out.println("Aucune position choisie. Action annulée.");
//                         }
//                     } else {
//                         // Exécution sans position
//                         chosenAction.execute(game.getBoard(), player, null);
//                     }
//                 }

//                 // Mise à jour du plateau
//                 game.getBoard().updateBuildings();
//                 game.getBoard().displayBoard();
//             }
//         }

//         // Affichage du gagnant
//         Player winner = game.isWinner();
//         if (winner != null) {
//             System.out.println("\nLe gagnant est : " + winner.getName());
//         }
//     }
// }
