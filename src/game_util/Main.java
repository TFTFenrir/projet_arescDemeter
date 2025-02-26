package game_util;

import game_util.building.*;
import game_util.resource.*;
import java.util.*;

public class Main {

    public static final Resource Warrior = new Warrior();
    public static final Building Farm = new Farm();
    public static final Resource Wood = new Wood();
    public static final Resource Ore = new Ore();
    
    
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
                    System.out.print("\nVeuilez choisir la taille de votre plateau : ");
                    int size = sc.nextInt();
                    sc.nextLine();
                    Board board = new Board(size);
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

                    /* Placement pour la ferme */
                    System.out.println("Ou voulez-vous construire votre ferme ? (y,x)");
                    int x1 = sc.nextInt();
                    int y1 = sc.nextInt();
                    sc.nextLine();
                    Position pos1 = new Position(x1, y1);

                    board.buildFarm(player1, pos1);

                    System.out.println(player1.getAllResources().toString());
                    
                    board.displayBoard();

                    /* Construction de l'Armée */
                    /* Ajout des ressources */
                    player1.addResource(Warrior, 100);
                    player1.addResource(new Sheep(), 100);
                    player1.addResource(new Wheat(), 100);
                    /* Placement pour l'armée */
                    System.out.println("Ou voulez-vous construire votre Armée ? (y,x)");
                    int x2 = sc.nextInt();
                    int y2 = sc.nextInt();
                    sc.nextLine();
                    Position pos2 = new Position(x2, y2);
                    
                    board.buildArmy(player1, pos2);
                    board.displayBoard();



                
                } catch (InputMismatchException e){
                    
                    System.out.println("La valeur entrée n'est pas correcte.");
        
                } finally {
        
                    sc.close();
                    
                }
        
                }
                
            
    
}