package game_util;

import game_util.building.*;
import game_util.resource.*;
import java.util.*;

public class Main {

    public static final Resource Warrior = new Warrior();
    public static final Building Farm = new Farm();


    public static void main(String[] args) throws InputMismatchException {

        Scanner sc = new Scanner(System.in);
        List<Player> players = new ArrayList<Player>();
        boolean gameEnded = false;

        try{    
                System.out.print("Bienvenue dans notre Projet !!!!\n\n");

                System.out.print("Choisissez le nombre de joueurs : ");
                int countOfPlayers = sc.nextInt();
                sc.nextLine();

                /* Création des joueurs */
                for (int i = 1; i <= countOfPlayers; i++) {
                    System.out.print("Choisissez un nom pour le joueur " + i + " : ");
                    String namePlayer = sc.nextLine();
                    Player player = new Player(namePlayer);
                    players.add(player);
                }

                /* Création du plateau */
                System.out.print("\nVeuilez choisir la taille de votre plateau : ");
                int size = sc.nextInt();
                sc.nextLine();
                Board board = new Board(size);
                board.generateBoard();
                board.displayBoard();

                /* Affiche les Tiles sans propriétaires */
                board.displayTilesByOwner(null);
                
                for (Player player : players) {
                    System.out.println(player);
                    player.addResource(Warrior, 30);
                    player.addBuilding(Farm, 2);
                    System.out.println(player + " possède " + player.countOfBuilding() + " bâtiments.");
                    System.out.println(player + " possède " + player.countOfResource() + " ressources.");
                }

                System.out.print("Veuillez entrer la position où vous voulez construire votre ferme : (sous la forme (x,y)) ");
                String pos = sc.nextLine();
                sc.nextLine();

                // board.buildFarm(players.get(0), board, pos);
                
                
                
                } catch (InputMismatchException e){
                    
                    System.out.println("La valeur entrée n'est pas correcte.");
        
                } finally {
        
                    sc.close();
                    
                }
        
                }
                
            
    
}