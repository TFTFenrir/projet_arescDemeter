package game;

import java.util.Map;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.parallel.Resources;

import game_util.Board;
import game_util.Player;
import game_util.Position;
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
     * exchange resources
     * @param player the player who wants to trade
     * if we want, we can do a method to exchange between two players
     */;
    public void exchangeRessources(Player player){
        List<String> lstResources = new ArrayList<>();
        try (Scanner sc = new Scanner(System.in)) {
            Map<Resource, Integer> resources = player.getAllResources();
            
            // Afficher les ressources que le joueur peut échanger
            System.out.println("Ressources disponibles pour l'échange (quantité >= 3) :");
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getValue() >= 3){
                    System.out.println(entry.getKey().getName() + " : " + entry.getValue());
                    lstResources.add(entry.getKey().getName());
                }
            }

            // Demander au joueur quelle ressource il veut échanger
            System.out.println("Entrez le nom de la ressource que vous voulez échanger (quantité >= 3) : ");
            String resourceToTrade = sc.nextLine().trim();
            Resource resource = null;

            // Vérifier si la ressource est valide et disponible en quantité suffisante
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getKey().getName().equalsIgnoreCase(resourceToTrade) && entry.getValue() >= 3){
                    resource = entry.getKey();
                    break;
                }
            }

            if (resource == null) {
                System.out.println("Ressource invalide ou quantité insuffisante.");
                return;
            }

            // Demander au joueur quelle ressource il veut recevoir
            System.out.println("Entrez le nom de la ressource que vous voulez recevoir : ");
            String resourceToReceive = sc.nextLine().trim();
            Resource newResource = new Resource(resourceToReceive);

            // Effectuer l'échange
            player.removeResource(resource, 3);
            player.addResource(newResource, 1);

            System.out.println("Échange effectué : 3 " + resource.getName() + " contre 1 " + newResource.getName());
        }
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
            this.board.buildPort(player, new Position(x, y));
        }
    }


}
