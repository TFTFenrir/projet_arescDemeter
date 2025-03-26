package game;

import java.util.Map;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.building.Port;
import game_util.resource.*;

/**
 * class to represent a game
 */
public abstract class Game {

    /**
     * attributes of the class Game
     */
    protected Board board;
    protected int nbPlayers;
    protected Player[] players;

    /**
     * constructor of some game
     */
    public Game(int size, int nbPlayers){
        this.board = new Board(size);
        this.nbPlayers = nbPlayers;
        this.players = new Player[nbPlayers];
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
    public Player[] getPlayers(){
        return this.players;
    }

    /**
     * display the board of the game
     */
    public void displayBoard(){
        this.board.displayBoard();
    }

    /**
     * name all the players of the list players
     */
    public void namePlayers(){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < this.nbPlayers; i++){
            System.out.println("Enter the name of the player " + i + " : ");
            this.players[i] = new Player(sc.nextLine());
        }
        sc.close();
    }



    /**
     * build a port on the board
     * @param player the player who wants to build the port
     */
    public void buildPort(Player player){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Entrez la position x du port : ");
            int x = sc.nextInt();
            System.out.println("Entrez la position y du port : ");
            int y = sc.nextInt();
            Position pos = new Position(x, y);
            this.board.buildPort(player, pos);
        }
    }

    public void startGame(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the board : ");
        int size = sc.nextInt();
        System.out.println("Enter the number of players : ");
        int nbPlayers = sc.nextInt();
        this.board = new Board(size);
        this.nbPlayers = nbPlayers;
        this.players = namePlayers(); // Corriger 
        sc.close();
    }

    /**
     * play a turn
     * @param player the player who will play the turn
     * @param n the number of the turn
     */
    public abstract void playATurn(Player player, int n);

    /**
     * calculate the score of the player
     */
    public abstract void calculateScore(Player player);

    /**
     * say if a player is the winner
     * @return the player who is the winner
     */
    public abstract Player isWinner();
    
}
