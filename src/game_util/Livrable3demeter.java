package game_util;

import game_util.building.*;
import game_util.resource.*;
import java.util.*;

public class Livrable3demeter {

    public static final Resource Warrior = new Warrior();
    public static final Building Farm = new Farm();
    public static final Resource Wood = new Wood();
    public static final Resource Ore = new Ore();
    public static final Resource Sheep = new Sheep();
    public static final Resource Wheat = new Wheat();

    public static void main(String[] args) throws InputMismatchException {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.println( "------------------- \n");
            System.out.println( "----- DEMETER ----- \n");
            System.out.println( "------------------- \n");
            Player player1 = new Player("toto");
            System.out.print("\nVeuilez choisir la taille de votre plateau : ");
            int size = sc.nextInt();
            sc.nextLine();
            Board board = new Board(size);
            board.generateBoard();
            board.displayBoard();
            System.out.println(player1.toString());
                    /* Construction de la ferme */

            /* Ajout des ressources */
            player1.addResource(Wood, 100);
            player1.addResource(Ore, 100);
            player1.addResource(Warrior, 100);
            player1.addResource(Sheep, 100);
            player1.addResource(Wheat, 100);
            player1.showRessources();

            /* Placement pour la ferme */
            System.out.println("Ou voulez-vous construire votre ferme ? (y,x)");
            System.out.println(player1.toString());
            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            sc.nextLine();
            Position pos1 = new Position(x1, y1);
            board.buildFarm(player1, pos1);   
            board.displayBoard();


            /* Amélioration en exploitation */
            System.out.println("Quel ferme doit être améliorer en exploitation ? (y,x)");
            System.out.println(player1.toString());
            System.out.println(player1.getAllBuildings().toString());
            int x4 = sc.nextInt();
            int y4 = sc.nextInt();
            sc.nextLine();
            Position pos4 = new Position(x4, y4);
            board.upgradeFarm(player1, pos4);
            board.displayBoard();

            /* Echange de ressources sans port */
            System.out.println("Echange de ressources sans port");
            System.out.println(player1.toString());
            player1.exchangeRessources();
            player1.showRessources();
            
            /* échange des ressources grâce à son port */




        } finally{
            sc.close();
        }

    }
}
