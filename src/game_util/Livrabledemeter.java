// package game_util;

// import game_util.building.*;
// import game_util.resource.*;
// import java.util.*;

// public class Livrabledemeter {

//     public static final Resource Warrior = new Warrior();
//     public static final Building Farm = new Farm();
//     public static final Resource Wood = new Wood();
//     public static final Resource Ore = new Ore();
//     public static final Resource Sheep = new Sheep();
//     public static final Resource Wheat = new Wheat();

//     public static void main(String[] args) throws InputMismatchException {
//         Scanner sc = new Scanner(System.in);
        
//         try {
//             System.out.println( "------------------- \n");
//             System.out.println( "----- DEMETER ----- \n");
//             System.out.println( "------------------- \n");
//             Player player1 = new Player("toto");
//             System.out.print("\nVeuilez choisir la taille de votre plateau : ");
//             int size = sc.nextInt();
//             sc.nextLine();
//             Board board = new Board(size);
//             board.generateBoard();
//             Position pos1 = board.getIslands().get(0).get(0);
//             Position pos2 = board.getIslands().get(0).get(1);
//             System.out.println(player1.toString());
//                     /* Construction de la ferme */

//             /* Ajout des ressources */
//             player1.addResource(Wood, 10);
//             player1.addResource(Ore, 10);
//             player1.addResource(Warrior, 10);
//             player1.addResource(Sheep, 10);
//             player1.addResource(Wheat, 10);
//             player1.showRessources();

//             /* Placement pour la ferme */
//             System.out.println("Ou voulez-vous construire votre ferme ? (y,x)");
//             System.out.println(player1.toString());
//             board.buildFarm(player1, pos1);   
//             board.displayBoard();


//             /* Amélioration en exploitation */
//             System.out.println("Quel ferme doit être améliorer en exploitation ? (y,x)");
//             System.out.println(player1.toString());
//             System.out.println(player1.getAllBuildings().toString());
//             board.upgradeFarm(player1, pos1);
//             board.displayBoard();

//             /* Echange de ressources sans port */
//             System.out.println("Echange de ressources sans port");
//             System.out.println(player1.toString());
//             player1.showRessources();
//             player1.exchangeRessources("Wood","Sheep");
//             player1.showRessources();
            
//             /* Achat d'un voleur */
//             player1.showRessources();
//             Thief voleur = new Thief();
//             player1.addResource(voleur, 1);
//             player1.showBuilding();

//             /* échange des ressources grâce à son port */
//             System.out.println("Echange de ressources avec port");
//             System.out.println("Ou construire le port");
//             board.buildPort(player1, pos2);
//             player1.showRessources();
//             player1.exchangeRessourcesWithPort("Wood","Sheep");
//             player1.showRessources();


//             player1.showBuilding();

//             board.displayTilesByOwner(player1);


//         } finally{
//             sc.close();
//         }

//     }
// }
