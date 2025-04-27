package game;

import java.util.*;
import game_util.*;

/**
 * class to represent a game
 */
public abstract class Game {

    /**
     * attributes of the class Game
     */
    protected Board board;
    protected int nbPlayers;
    protected List<Player> players;

    /**
     * constructor of some game
     */
    public Game(int width, int height, int nbPlayers){
<<<<<<< HEAD
        this.board = new Board(width,height);
=======
        this.board = new Board(width, height);
>>>>>>> e000313799c1c09591b3d291f190a3b64b270614
        this.nbPlayers = nbPlayers;
        this.players = new ArrayList<Player>();
    }

    /**
     * give us the board of the game
     * @return the board of the game
     */
    public Board getBoard(){
        return this.board;
    }

    /**
     * give us the number of players in the game
     * @return the number of players in the game
     */
    public int getNbPlayers(){
        return this.nbPlayers;
    }

    /**
     * give us the players of the game
     * @return the players of the game
     */
    public List<Player> getPlayers(){
        return this.players;
    }

    /**
     * Give us a specific player of the game
     * @param i the index of the player
     * @return the player at index i
     */
    public Player getPlayer(int i) {
        return this.players.get(i);
    }

    /**
     * display the board of the game
     */
    public void displayBoard(){
        this.board.displayBoard();
    }

    /**
     * name all the players of the list players
     * @param nbPlayers the number of players
     * @return the array of players
     */
    public void namePlayers(int nbPlayers) {
        Scanner sc = new Scanner(System.in);
    
        for (int i = 0; i < nbPlayers; i++) {
            String playerName;
            do {
                System.out.print("Entrez le nom du joueur " + i + " (au moins 2 caractères) : ");
                playerName = sc.nextLine().trim();
                if (playerName.length() < 2) {
                    System.out.println("Nom invalide. Veuillez entrer un nom d'au moins 2 caractères.");
                }
            } while (playerName.length() < 2);
    
            Player player = new Player(playerName);
            this.players.add(player);
        }
    
        System.out.println("Les joueurs sont : ");
        for (Player player : this.players) {
            System.out.println("- " + player.getName());
        }
    }



    /**
     * build a port on the board
     * @param player the player who wants to build the port
     */
    public void buildPort(Player player){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Entrez la position x du port : ");
            int x = sc.nextInt();
            System.out.print("Entrez la position y du port : ");
            int y = sc.nextInt();
            Position pos = new Position(x, y);
            this.board.buildPort(player, pos);
        }
    }

    /**
     * start the game
     */
    public void startGame(){
        Scanner sc = new Scanner(System.in);
<<<<<<< HEAD
        System.out.println("Enter the width of the board : ");
        int width = sc.nextInt();
        System.out.println("Enter the height of the board : ");
        int height = sc.nextInt();
        System.out.println("Enter the number of players : ");
        int nbPlayers = sc.nextInt();
        this.board = new Board(width ,height);
=======
        System.out.println("Entrez la largeur de la board : ");
        int width = sc.nextInt();
        System.out.println("Entrez la hauteur de la board : ");
        int height = sc.nextInt();
        System.out.println("Enter the number of players : ");
        int nbPlayers = sc.nextInt();
        this.board = new Board(width, height);
>>>>>>> e000313799c1c09591b3d291f190a3b64b270614
        this.nbPlayers = nbPlayers;
        namePlayers(nbPlayers);
        sc.close();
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
     * play a turn
     * @param player the player who will play the turn
     * @param n the number of the turn
     */
    public abstract void playATurn(Player player);

    /**
     * calculate the score of the player
     */
    public abstract void calculateScore(Player player);

    /**
     * say if a player is the winner
     * @return the player who is the winner
     */
    public abstract Player isWinner();

    /**
     * display the actions that the player can do
     * @param player the player who wants to do the action
     */
    public abstract void displayActions(Player player);

}
