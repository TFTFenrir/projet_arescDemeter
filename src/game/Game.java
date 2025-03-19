package game;

import java.util.Map;
import java.util.Scanner;

import game_util.Board;
import game_util.Player;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Wood;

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
     * exchange ressources
     * @param player the player who want to trade
     * if we want, we can do a method to exchange resources between two players
     */
    public void exchangeRessources(Player player){
        System.out.println(player.getAllResources());
        System.out.println("Enter the resource you want to trade : ");
        Scanner sc = new Scanner(System.in);
        String resource = sc.nextLine();
        

    }
}
