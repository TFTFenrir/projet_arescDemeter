package game_util;

import game_util.building.*;
import game_util.resource.*;
import java.util.*;

public class Main {

    public static final Resource Warrior = new Warrior();
    public static final Building Farm = new Farm();
    public static final Resource Wood = new Wood();
    public static final Resource Ore = new Ore();
    public static final Resource Sheep = new Sheep();
    public static final Resource Wheat = new Wheat();
    
    
        public static void main(String[] args) throws InputMismatchException {
    
            Scanner sc = new Scanner(System.in);
            // List<Player> players = new ArrayList<Player>();
            // boolean gameEnded = false;
    
            try{    
                    System.out.print("Bienvenue dans notre Projet !!!!\n\n");
    
                    // System.out.print("Choisissez le nombre de joueurs : ");
                    // int countOfPlayers = sc.nextInt();
                    // sc.nextLine();
    
                    /* Création des joueurs */
                    // for (int i = 1; i <= countOfPlayers; i++) {
                    //     System.out.print("Choisissez un nom pour le joueur " + i + " : ");
                    //     String namePlayer = sc.nextLine();
                    //     Player player = new Player(namePlayer);
                    //     players.add(player);
                    // }
    
                    Player player1 = new Player("Player1");
    
                    /* Création du plateau */
                    System.out.print("\nVeuilez choisir la hauteur de votre plateau : ");
                    int has = sc.nextInt();
                    System.out.print("\nVeuilez choisir la largeur de votre plateau : ");
                    int width = sc.nextInt();
                    sc.nextLine();
                    Board board = new Board(width, has);
                    board.generateBoard();
                    board.displayBoard();
    
                    /* Affiche les Tiles sans propriétaires */
                    board.displayTilesByOwner(null);
                    
                    // for (Player player : players) {
                    //     System.out.println(player);
                    //     player.addResource(Warrior, 30);
                    //     player.addBuilding(Farm, 2);
                    //     System.out.println(player + " possède " + player.countOfBuilding() + " bâtiments.");
                    //     System.out.println(player + " possède " + player.countOfResource() + " ressources.");
                    // }
                    /* Construction de la ferme */

                    /* Ajout des ressources */
                    player1.addResource(Wood, 100);
                    player1.addResource(Ore, 100);
                    player1.addResource(Warrior, 100);
                    player1.addResource(Sheep, 100);
                    player1.addResource(Wheat, 100);
                    /* Placement pour la ferme */
                    System.out.println("Ou voulez-vous construire votre ferme ? (y,x)");
                    int x1 = sc.nextInt();
                    int y1 = sc.nextInt();
                    sc.nextLine();
                    Position pos1 = new Position(x1, y1);

                    board.buildFarm(player1, pos1);   
                    board.displayBoard();

                    /* Amélioration en exploitation */
                    System.out.println("Améliorer la ferme en exploitation ? (y,x)");
                    int x4 = sc.nextInt();
                    int y4 = sc.nextInt();
                    sc.nextLine();
                    Position pos4 = new Position(x4, y4);
                    board.upgradeFarm(player1, pos4);
                    board.displayBoard();

                    /* Construction de l'Armée */
                    /* Ajout des ressources */
                    /* Placement pour l'armée */
                    System.out.println("Ou voulez-vous construire votre Armée ? (y,x)");
                    int x2 = sc.nextInt();
                    int y2 = sc.nextInt();
                    sc.nextLine();
                    Position pos2 = new Position(x2, y2);
                    board.buildArmy(player1, pos2);
                    board.displayBoard();
                    /** Améliore en camp 
                    System.out.println("Améliorer le camp en armée ? (y,x)");
                    int x3 = sc.nextInt();
                    int y3 = sc.nextInt();
                    sc.nextLine();
                    Position pos3 = new Position(x3, y3);
                    board.upgradeArmy(player1, pos3);
                    board.displayBoard();
                    */

                    /* contruiction d'un port */
                    System.out.println("Ou voulez-vous construire votre Port ? (y,x)");
                    int x5 = sc.nextInt();
                    int y5 = sc.nextInt();
                    sc.nextLine();
                    Position pos5 = new Position(x5, y5);
                    board.buildPort(player1,pos5);
                    board.displayBoard();


                
                } catch (InputMismatchException e){
                    
                    System.out.println("La valeur entrée n'est pas correcte.");
        
                } finally {
        
                    sc.close();
                    
                }
        
                }
                
            
    
}