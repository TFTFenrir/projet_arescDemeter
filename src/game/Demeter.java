package game;

import game_util.Player;
import game_util.Position;
import game_util.actions.Actions;
import game_util.actions.BuildExploitationAction;
import game_util.actions.BuildFarmAction;
import game_util.actions.BuildPortAction;
import game_util.actions.BuyThiefAction;
import game_util.actions.NothingAction;
import game_util.actions.PlayThiefAction;
import game_util.actions.TradeWithPortAction;
import game_util.actions.TradeWithoutPortAction;
import game_util.building.Exploitation;
import game_util.building.Farm;
import game_util.building.Port;
import game_util.resource.*;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;
/**
 * class to represent the game Demeter
 */
public class Demeter extends Game {

    /**
     * Attributes of the class Demeter
     */
    protected int nbThiefs;
    // Actions availables for the game ---------------------------------
    protected Actions buildFarmAction = new BuildFarmAction();
    protected Actions buildPortAction = new BuildPortAction();
    protected Actions tradeWithPortAction = new TradeWithPortAction();
    protected Actions tradeWithoutPortAction = new TradeWithoutPortAction();
    protected Actions playThiefAction = new PlayThiefAction();
    protected Actions buyThiefAction = new BuyThiefAction();
    protected Actions buildExploitationAction = new BuildExploitationAction();
    protected Actions NothingActions = new NothingAction();
    protected Scanner sc = new Scanner(System.in);
    // ------------------------------------------------------------------
    protected Actions[] actions = {
        buildFarmAction,
        buildPortAction,
        buildExploitationAction,
        tradeWithPortAction,
        tradeWithoutPortAction,
        playThiefAction,
        buyThiefAction,
        NothingActions
    };
    

    /**
     * Constructor of the class Demeter
     * @param size the size of the board
     * @param nbPlayers the number of players
     * @param nbThiefs the number of thiefs
     */
    public Demeter(int width, int height, int nbPlayers, int nbThiefs){
        super(width, height, nbPlayers);
        this.nbThiefs = nbThiefs;
        this.sc = new Scanner(System.in);
    }
    /**
     * give us the number of thief
     * @return the number of thief  
     */
    public int getNbThiefs(){
        return this.nbThiefs;
    }

    /**
     * Give us the possible actions for the game
     * @return the possible actions for the game
     */
    public Actions[] getActions(){
        return this.actions;
    }

    public void addPlayer(Player player) {
        this.players.add(player);
    }

    /**
     * Build a farm on the board
     * @param player the player who wants to build the farm
     * @param pos the position where the player wants to build the farm
     */
    public void buildFarm(Player player, Position pos){
        this.board.buildFarm(player, pos);
    }

    /**
     * Verify if the player can buy a thief
     * @param player the player who wants to buy a thief
     * @return true if the player can buy a thief, else false
     */
    public boolean canBuyThief(Player player) {
        if (this.nbThiefs > 0) {
            return player.hasResource(new Ore(), 1) &&
                   player.hasResource(new Wood(), 1) &&
                   player.hasResource(new Wheat(), 1);
        }
        return false;
    }

    /**
     * Buy a thief
     * @param player the player who wants to buy a thief
     */
    public void buyThief(Player player){
        if (canBuyThief(player)){
            player.removeResource(new Ore(),1);
            player.removeResource(new Wood(),1);
            player.removeResource(new Wheat(),1);
            player.addResource(new Thief(), 1);
            this.nbThiefs--;
            System.out.println("Le joueur " + player.getName() + " a acheté un voleur. Il en reste " + this.nbThiefs + " voleurs.");
        }
    }

    /**
     * Use a thief
     * @param player the player who wants to use the thief
     */
    public void useThief(Player player) {
        Resource resource = null;
        String resourceToSteal = null; 
        System.out.println("Quelle ressource voulez-vous voler ? (Options: Ore, Wood, Wheat)");
        resourceToSteal = this.sc.nextLine().trim();
        switch (resourceToSteal.toLowerCase()) {
            case "ore":
                resource = new Ore();
                break;
            case "wood":
                resource = new Wood();
                break;
            case "wheat":
                resource = new Wheat();
                break;
            default:
                System.out.println("Ressource invalide.");
                return;
        }
        int stolenCount = 0;
        if (player != null && resource != null) {
            for (Player otherPlayer : this.players) {
                if (!otherPlayer.equals(player) && otherPlayer.hasResource(resource, 1)) {
                    otherPlayer.removeResource(resource, 1);
                    stolenCount++;
                }
            }
            player.addResource(resource, stolenCount);
            player.removeResource(new Thief(), 1);
            System.out.println("Vous avez volé " + stolenCount + " " + resourceToSteal + "(s).");
        }
    }

    /**
    * method to play a turn
    * @param player the player who plays
    * The method displays the player who plays and the actions possible
    */
    public void playATurn(Player player) {
        this.board.displayBoard();
        System.out.println("###   " + player.getName() + " joue  ###");

        // Récolter les ressources et les afficher
        player.harvest(this.board);
        player.showRessources();

        // Afficher les actions possibles
        this.displayActions(player);

        Actions action = null;
        int actionNumber = -1;

        // Redemander une action tant qu'elle ne peut pas être exécutée
        do {
            try {
                System.out.print("Entrez le numéro de l'action que vous voulez faire : ");
                if (this.sc.hasNextInt()) {
                    actionNumber = this.sc.nextInt();
 
                    if (actionNumber >= 0 && actionNumber < actions.length) {
                        action = this.actions[actionNumber];
                        
                        if (!action.canBeExecuted(player,this.board)) {
                            System.out.println("Cette action ne peut pas être exécutée. Veuillez en choisir une autre.");
                            action = null; // Réinitialiser l'action
                        }
                        if (actionNumber == 6 && this.nbThiefs < 0) {
                            System.out.println("Il n'y a plus de voleurs.");
                            action = null; // Réinitialiser l'action
                        }
                    } else {
                        System.out.println("Numéro d'action invalide. Veuillez entrer un numéro valide.");
                    }
                } else {
                    System.out.println("Entrée invalide. Veuillez entrer un numéro d'action.");
                    this.sc.nextLine(); // Consommer l'entrée invalide
                }
            } catch (NoSuchElementException e) {
                System.out.println("Erreur : aucune entrée disponible. Veuillez réessayer.");
                this.sc = new Scanner(System.in); // Réinitialiser le scanner si nécessaire
            }
        } while (action == null);
        if (actionNumber == 6){
            this.nbThiefs--;
            System.out.println("Il reste " + this.nbThiefs + " voleurs.");
        }
        // Si l'action nécessite une position
        if (actionNumber <= 2) { // Supposons que les actions nécessitant une position sont les 3 premières
            Position pos = null;
            do {
                try {
                    System.out.println("Entrez la position où vous voulez " + action.toString() + " : ");
                    if (this.sc.hasNextInt()) {
                        int x = this.sc.nextInt();
                        int y = this.sc.nextInt();
                        pos = new Position(x, y);
 
                        if (x < 0 || x >= this.board.getWidth() || y < 0 || y >= this.board.getHeight()) {
                            System.out.println("Position invalide. Les coordonnées pour la largeur doivent être comprises entre 0 et " + (this.board.getWidth() - 1) + ".");
                            System.out.println("Position invalide. Les coordonnées pour la hauteur doivent être comprises entre 0 et " + (this.board.getHeight() - 1) + ".");
                            pos = null; // Réinitialiser la position
                        } else if (!action.canBeExecutedAt(this.board, pos, player)) {
                            System.out.println("Cette action ne peut pas être exécutée à cette position. Veuillez entrer une position valide.");
                            pos = null; // Réinitialiser la position
                        }
                    } else {
                        System.out.println("Entrée invalide. Veuillez entrer des coordonnées valides.");
                        this.sc.next(); // Consommer l'entrée invalide
                    }
                } catch (NoSuchElementException e) {
                    System.out.println("Erreur : aucune entrée disponible. Veuillez réessayer.");
                    this.sc = new Scanner(System.in); // Réinitialiser le scanner si nécessaire
                }
            } while (pos == null);
 
            // Exécuter l'action avec la position
            action.execute(this.board, player, pos);
        } else {
            // Exécuter l'action sans position
            Position defaultPos = new Position(0, 0); // Position par défaut
            action.execute(this.board, player, defaultPos);
        }
    }   
       

    /**
     * Define how a player can become the winner of the game
     * @return the player who is the winner
     */
    public Player isWinner() {
        for (Player player : this.players) {
            if (player.getScore() >= 12) {
                return player;
            }
        }
        return null;
    }

    /**
     * Calculate the score of the player
     * One farm = 1 point
     * One exploitation = 2 points
     * If the player is on two different islands, he wins 2 points
     * If the player is on more than two different islands, he wins 2 more points
     * @param player the player's score to calculate
     */
    public void calculateScore(Player player) {
        int score = 0;
        score += player.getAllBuildings().keySet().stream().filter(building -> building instanceof Farm).count();
        score += player.getAllBuildings().keySet().stream().filter(building -> building instanceof Exploitation).count() * 2;
        if (this.board.getIslandsByOwner(player).size() == 2) {
            score += 1;
        } else if (this.board.getIslandsByOwner(player).size() > 2) {
            score += 2;
        }
        player.addScore(score - player.getScore());
    }

    /**
    * Start the game
    */
    public void startGame() {
        Scanner sc = new Scanner(System.in);
        // Tour 1 : Du joueur 0 au joueur n-1
        for (int i = 0; i < this.nbPlayers; i++) {
            this.players.get(i).addResource(new Ore(), 1);
            this.players.get(i).addResource(new Wood(), 1);
            this.players.get(i).addBuilding(new Port(), 1);
            System.out.println(this.players.get(i).getName() + ", entrez la position où vous voulez construire votre ferme : ");
            Position pos = null;

            do {
                try {
                    System.out.print("Entrez les coordonnées (ligne, colonne) : ");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    pos = new Position(x, y);

                    if (x < 0 || x >= this.board.getWidth() || y < 0 || y >= this.board.getHeight()) {
                        System.out.println("Position invalide. Les coordonnées pour la largeur doivent être comprises entre 0 et " + (this.board.getWidth() - 1) + ".");
                        System.out.println("Position invalide. Les coordonnées pour la hauteur doivent être comprises entre 0 et " + (this.board.getHeight() - 1) + ".");
                        pos = null; // Réinitialiser la position
                    } else if (!actions[0].canBeExecutedAt(this.board, pos, this.players.get(i))) {
                        System.out.println("Cette action ne peut pas être exécutée à cette position. Veuillez entrer une position valide.");
                        pos = null; // Réinitialiser la position
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrée invalide. Veuillez entrer des coordonnées valides.");
                    sc.next(); // Consommer l'entrée invalide
                }
            } while (pos == null);

            actions[0].execute(this.board, this.players.get(i), pos);
            this.board.displayBoard();
        }

        // Tour 2 : Du joueur n-1 au joueur 0
        for (int i = this.nbPlayers - 1; i >= 0; i--) {
            this.players.get(i).addResource(new Ore(), 1);
            this.players.get(i).addResource(new Wood(), 1);

            System.out.println(this.players.get(i).getName() + ", entrez la position où vous voulez construire votre ferme : ");
            Position pos = null;

            do {
                try {
                    System.out.print("Entrez les coordonnées (ligne, colonne) : ");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    pos = new Position(x, y);

                    if (x < 0 || x >= this.board.getWidth() || y < 0 || y >= this.board.getHeight()) {
                        System.out.println("Position invalide. Les coordonnées pour la largeur doivent être comprises entre 0 et " + (this.board.getWidth() - 1) + ".");
                        System.out.println("Position invalide. Les coordonnées pour la hauteur doivent être comprises entre 0 et " + (this.board.getHeight() - 1) + ".");
                        pos = null; // Réinitialiser la position
                    } else if (!actions[0].canBeExecutedAt(this.board, pos, this.players.get(i))) {
                        System.out.println("Cette action ne peut pas être exécutée à cette position. Veuillez entrer une position valide.");
                        pos = null; // Réinitialiser la position
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrée invalide. Veuillez entrer des coordonnées valides.");
                    sc.next(); // Consommer l'entrée invalide
                }
            } while (pos == null);

            actions[0].execute(this.board, this.players.get(i), pos);
            this.players.get(i).removeBuilding(new Port(), 1);
            this.board.displayBoard();
        }
    }
    

   /**
     * method to display the actions possible for a player
     * @param player the player who plays
     */
    public void displayActions(Player player) {
        System.out.println("Actions possibles :");
        int numAction = 0;
        for (Actions action : actions) {
            if (numAction == 6){
                if (this.nbThiefs > 0){
                    if(action.canBeExecuted(player, this.board)){ 
                    System.out.println(numAction + " : " + action.toString());
                    } 
                } 
            } 
            else{ if (action.canBeExecuted(player, this.board)){
                System.out.println(numAction + " : " + action.toString());
            
            }}
            numAction++;
        }
        numAction++;
    }

    /**
    * Display the objective of the game
    */
    public void displayObjective() {
        System.out.println("\t\t┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓");
        System.out.println("\t\t┃              Objectif du jeu               ┃");
        System.out.println("\t\t┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛");
        System.out.println("\tL'objectif du jeu est d'atteindre 12 points.");
        System.out.println("\tUn joueur peut gagner des points de victoire en construisant des fermes et des exploitations,");
        System.out.println("\tet en contrôlant des îles.");
        System.out.println("\tChaque ferme vaut 1 point, chaque exploitation vaut 2 points,");
        System.out.println("\tEnsuite, chaque joueur sur 2 îles différentes vaut 1 points bonus");
        System.out.println("\tet chaque joueur sur plus de 2 îles différentes vaut 2 points bonus.");
        }

}


    
