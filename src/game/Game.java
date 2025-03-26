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
    protected List<Player> players;

    /**
     * constructor of some game
     */
    public Game(int size, int nbPlayers){
        this.board = new Board(size);
        this.nbPlayers = nbPlayers;
        this.players = new ArrayList<>(nbPlayers);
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
            Player player = new Player(sc.nextLine());
            this.players.add(player);
        }
        sc.close();
    }

    /**
     * create a resource based on the name of the resource
     * @param name the name of the resource
     * @return the resource created
     * change for the hashmap of the player with all the ressources created at the beginning
     */
    public Resource createRessource(String name){
        switch (name){
            case "Ore":
                return new Ore();
            case "Wood":
                return new Wood();
            case "Wheat":
                return new Wheat();
            case "Sheep":
                return new Sheep();
            default:
                return null;
        }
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
            Resource newResource = createRessource(resourceToTrade);
            while (!lstResources.contains(resourceToTrade)) {
                System.out.println("Ressource invalide.");
                System.out.println("Veuillez entrer une ressource valide : ");
                resourceToTrade = sc.nextLine().trim();
                newResource = createRessource(resourceToTrade);
            }

            // Demander au joueur quelle ressource il veut recevoir
            System.out.println("Entrez le nom de la ressource que vous voulez recevoir : ");
            System.out.println("Options : Ore, Wood, Wheat, Sheep");
            String resourceToReceive = sc.nextLine().trim();
            Resource resource = createRessource(resourceToReceive);
            while (resource == null) {
                System.out.println("Ressource invalide.");
                System.out.println("Veuillez entrer une ressource valide : ");
                resourceToReceive = sc.nextLine().trim();
                resource = createRessource(resourceToReceive);
            }

            // Effectuer l'échange
            player.removeResource(resource, 3);
            player.addResource(newResource, 1);

            System.out.println("Échange effectué : 3 " + newResource.getName() + " contre 1 " + resource.getName());
        }
    }

    /**
     * exchange resources
     * @param player the player who wants to trade
     * if we want, we can do a method to exchange between two players
     */;
     public void exchangeRessourcesWithPort(Player player){
        Port port = new Port();
        if (port.hasPort(this.board, player)){
            try (Scanner sc = new Scanner(System.in)) {
                Map<Resource, Integer> resources = player.getAllResources();
                List<String> lstResources = new ArrayList<>();
                
                // Afficher les ressources que le joueur peut échanger
                System.out.println("Ressources disponibles pour l'échange (quantité >= 2) :");
                for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                    if (entry.getValue() >= 2){
                        System.out.println(entry.getKey().getName() + " : " + entry.getValue());
                        lstResources.add(entry.getKey().getName());
                    }
                }

                // Demander au joueur quelle ressource il veut échanger
                System.out.println("Entrez le nom de la ressource que vous voulez échanger (quantité >= 2) : ");
                String resourceToTrade = sc.nextLine().trim();
                Resource newResource = createRessource(resourceToTrade);
                while (!lstResources.contains(resourceToTrade)) {
                    System.out.println("Ressource invalide.");
                    System.out.println("Veuillez entrer une ressource valide : ");
                    resourceToTrade = sc.nextLine().trim();
                    newResource = createRessource(resourceToTrade);
                }

                // Demander au joueur quelle ressource il veut recevoir
                System.out.println("Entrez le nom de la ressource que vous voulez recevoir : ");
                System.out.println("Options : Ore, Wood, Wheat, Sheep");
                String resourceToReceive = sc.nextLine().trim();
                Resource resource = createRessource(resourceToReceive);
                while (resource == null) {
                    System.out.println("Ressource invalide.");
                    System.out.println("Veuillez entrer une ressource valide : ");
                    resourceToReceive = sc.nextLine().trim();
                    resource = createRessource(resourceToReceive);
                }

                // Effectuer l'échange
                player.removeResource(resource, 2);
                player.addResource(newResource, 1);

                System.out.println("Échange effectué : 2 " + newResource.getName() + " contre 1 " + resource.getName());
            }
        } else {
            System.out.println("Vous n'avez pas de port sur le plateau.");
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
    public abstract void calculateScore();

    /**
     * say if a player is the winner
     * @return the player who is the winner
     */
    public abstract Player isWinner();

}
