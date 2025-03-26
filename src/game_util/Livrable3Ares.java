package game_util;

import game_util.building.*;
import game_util.resource.*;
import java.util.*;

public class Livrable3Ares {

    public static final Resource Warrior = new Warrior();
    public static final Building Farm = new Farm();
    public static final Resource Wood = new Wood();
    public static final Resource Ore = new Ore();
    public static final Resource Sheep = new Sheep();
    public static final Resource Wheat = new Wheat();

    public static void main(String[] args) throws InputMismatchException {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.println( "--------------------- \n");
            System.out.println( "-------- ARES ------- \n");
            System.out.println( "--------------------- \n");
            Player player1 = new Player("toto");
            System.out.print("\nVeuilez choisir la taille de votre plateau : ");
            int size = sc.nextInt();
            sc.nextLine();
            Board board = new Board(size);
            board.generateBoard();
            Position pos1 = board.getIslands().get(0).get(0);
            Position pos2 = board.getIslands().get(0).get(1);

            /* Ajout des ressources */
            player1.addResource(Wood, 100);
            player1.addResource(Ore, 100);
            player1.addResource(Warrior, 100);
            player1.addResource(Sheep, 100);
            player1.addResource(Wheat, 100);

            /* Placement d'une armée */
            player1.showRessources();
            System.out.println("Achat d'une armée");
            board.buildArmy(player1, pos1);

            /* Ajout de warrior dans l'armée */
            player1.showRessources();
            System.out.println("Achat d'un guerrier");
            player1.addWarrior();
            

            player1.showRessources();
            

            /* Echange de ressources sans port */

            
            /* Achat d'un voleur */


            /* échange des ressources grâce à son port */


        } finally{
            sc.close();
        }

    }
}
