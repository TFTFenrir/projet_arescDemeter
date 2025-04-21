package game;

import game_util.Player;
import game_util.Position;
import game_util.Board;
import game_util.actions.Actions;
import game_util.actions.BuildExploitationAction;
import game_util.actions.BuildFarmAction;
import game_util.actions.BuildPortAction;
import game_util.actions.BuyThiefAction;
import game_util.actions.PlayThiefAction;
import game_util.actions.TradeWithPortAction;
import game_util.actions.TradeWithoutPortAction;
import game_util.building.Exploitation;
import game_util.building.Farm;
import game_util.resource.*;
import java.util.Map;
import java.util.Scanner;
import java.util.*;
/**
 * class to represent the game Demeter
 */
public class Demeter extends Game {

    /**
     * Attributes of the class Demeter
     */
    protected int nbThiefs;
    protected List<Player> players;
    protected int nbPlayers;
    // Actions availables for the game ---------------------------------
    protected Actions buildFarmAction = new BuildFarmAction();
    protected Actions buildPortAction = new BuildPortAction();
    protected Actions tradeWithPortAction = new TradeWithPortAction();
    protected Actions tradeWithoutPortAction = new TradeWithoutPortAction();
    protected Actions playThiefAction = new PlayThiefAction();
    protected Actions buyThiefAction = new BuyThiefAction();
    protected Actions buildExploitationAction = new BuildExploitationAction();
    // ------------------------------------------------------------------
    protected Actions[] actions = {
        buildFarmAction,
        buildPortAction,
        buildExploitationAction,
        tradeWithPortAction,
        tradeWithoutPortAction,
        playThiefAction,
        buyThiefAction,
    };
    

    /**
     * Constructor of the class Demeter
     * @param size the size of the board
     * @param nbPlayers the number of players
     * @param nbThiefs the number of thiefs
     */
    public Demeter(int size, int nbPlayers, int nbThiefs){
        super(size, nbPlayers);
        this.nbThiefs = nbThiefs;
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
        if (this.nbThiefs > 0){
            Map<Resource, Integer> resources = player.getAllResources();
            boolean hasEnoughtOre = false;
            boolean hasEnoughtWood = false;
            boolean hasEnoughtWheat = false;
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getKey() instanceof Ore){
                    hasEnoughtOre = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wood){
                    hasEnoughtWood = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wheat){
                    hasEnoughtWheat = entry.getValue() >= 1;
                }
            }
            return hasEnoughtOre && hasEnoughtWood && hasEnoughtWheat;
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
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            System.out.println("Quelle ressource voulez-vous voler ? (Options: Ore, Wood, Wheat)");
            resourceToSteal = scanner.nextLine().trim();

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
        }
        int stolenCount = 0;
        if (player != null && resource != null) {
            for (Player otherPlayer : this.players) {
                if (!otherPlayer.equals(player)) {
                    Map<Resource, Integer> resources = otherPlayer.getAllResources();
                    boolean hasEnoughResource = false;
                    for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
                        if (resource.getClass().isInstance(entry.getKey())) {
                            hasEnoughResource = entry.getValue() >= 1;
                            break;
                        }
                    }
                    if (hasEnoughResource) {
                        otherPlayer.removeResource(resource, 1);
                        stolenCount++;
                    }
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
     * @param n the number of the turn
     * The method displays the player who plays and the actions possible
     */
    public void playATurn(Player player){
        System.out.println("###   " + player.getName() + " joue  ###");
        // Recolter les resources de du joueurs et les afficher
        player.harvest(this.board);
        player.showRessources();        
        // Afficher les actions possibles
        this.displayActions(player);
        // Choisir une action
        Scanner sc = new Scanner(System.in);
        System.out.println("Entrez le numéro de l'action que vous voulez faire : ");
        int actionNumber = sc.nextInt();
        // Executer l'action
        if (actionNumber >= 0 && actionNumber < actions.length){
            Actions action = this.actions[actionNumber];
            if (action.canBeExecuted(player)){
                if (actionNumber <= 2){
                    System.out.println("Entrez la position où vous voulez " + action.toString() + " : ");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    Position pos = new Position(x, y);
                    if (action.canBeExecutedAt(this.board, pos, player)){
                        action.execute(this.board, player, pos);
                    } 
                    else {
                        System.out.println("Cette action ne peut pas être exécutée à cette position");
                    }
                Position pos2 = new Position(0, 0); 
                action.execute(this.board, player, pos2);
                } 
                else {
                System.out.println("Cette action ne peut pas être exécutée");
                }
            }
        }
        sc.close();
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
            score += 2;
        } else if (this.board.getIslandsByOwner(player).size() > 2) {
            score += 4;
        }
        player.addScore(score);
    }

    /**
     * Checks if one player has enough points to win the game
     * If one player has 12 points, launches a function to announce the winner
     */
    public void checkWinner() {
        Player winner = isWinner();
        if (winner != null) {
            announceWinner(winner);
        }
    }
        

    /* Announces the winner of the game and ends the game */
    public void announceWinner(Player winner) {
        System.out.println("Le joueur " + winner.getName() + " a gagné la partie !");
        System.exit(0);
    }

    /**
     * Start the game
     */
    public void startGame() {
        try (Scanner sc = new Scanner(System.in)) {

            // Tour 1 : du joueur 0 au joueur n-1
            for (int i = 0; i < this.nbPlayers; i++) {
                this.players.get(i).addResource(new Ore(), 1);
                this.players.get(i).addResource(new Wood(), 1);
                System.out.println("Joueur " + (i + 1) + ", entrez la position où vous voulez construire votre ferme : ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                Position pos = new Position(x, y);
                actions[0].execute(this.board, this.players.get(i), pos);
            }

            // Tour 2 : du joueur n-1 au joueur 0
            for (int i = this.nbPlayers - 1; i >= 0; i--) {
                this.players.get(i).addResource(new Ore(), 1);
                this.players.get(i).addResource(new Wood(), 1);
                System.out.println("Joueur " + (i + 1) + ", entrez la position où vous voulez construire votre ferme : ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                Position pos = new Position(x, y);
                actions[0].execute(this.board, this.players.get(i), pos);
            }
        } catch (Exception e) {
            System.out.println("Une erreur est survenue : " + e.getMessage());
        }

        // try (Scanner sc = new Scanner(System.in)) {
        //     System.out.println("Entrez le nombre de joueurs : ");
        //     int nbPlayers = sc.nextInt();
        //     this.nbPlayers = nbPlayers;
        //     this.players = Arrays.asList(this.namePlayers(nbPlayers));
        //     System.out.println("Entrez la taille du plateau : ");
        //     int size = sc.nextInt();
        //     this.board = new Board(size);
        //     this.board.generateBoard();

        //     // Tour 1 : du joueur 0 au joueur n-1
        //     for (int i = 0; i < this.nbPlayers; i++) {
        //         this.players.get(i).addResource(new Ore(), 1);
        //         this.players.get(i).addResource(new Wood(), 1);
        //         System.out.println("Joueur " + (i + 1) + ", entrez la position où vous voulez construire votre ferme : ");
        //         int x = sc.nextInt();
        //         int y = sc.nextInt();
        //         Position pos = new Position(x, y);
        //         actions[0].execute(this.board, this.players.get(i), pos);
        //     }

        //     // Tour 2 : du joueur n-1 au joueur 0
        //     for (int i = this.nbPlayers - 1; i >= 0; i--) {
        //         this.players.get(i).addResource(new Ore(), 1);
        //         this.players.get(i).addResource(new Wood(), 1);
        //         System.out.println("Joueur " + (i + 1) + ", entrez la position où vous voulez construire votre ferme : ");
        //         int x = sc.nextInt();
        //         int y = sc.nextInt();
        //         Position pos = new Position(x, y);
        //         actions[0].execute(this.board, this.players.get(i), pos);
        //     }
        // } catch (Exception e) {
        //     System.out.println("Une erreur est survenue : " + e.getMessage());
        // }
    }

    /**
     * method to display the actions possible for a player
     * @param player the player who plays
     */
    public void displayActions(Player player) {
        System.out.println("Actions possibles :");
        int numAction = 0;
        for (Actions action : actions) {
            if (action.canBeExecuted(player)) {
                System.out.println(numAction + " : " + action.toString());
                numAction++;
            }
        }
    }
}