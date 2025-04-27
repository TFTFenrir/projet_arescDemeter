// package game_util;

// import game_util.building.*;
// import game_util.resource.*;
// import java.util.*;

// public class Livrableares {

//     public static final Resource Warrior = new Warrior();
//     public static final Building Farm = new Farm();
//     public static final Resource Wood = new Wood();
//     public static final Resource Ore = new Ore();
//     public static final Resource Sheep = new Sheep();
//     public static final Resource Wheat = new Wheat();

//     public static void main(String[] args) throws InputMismatchException {
//         Scanner sc = new Scanner(System.in);
        
//         try {
//             System.out.println( "--------------------- \n");
//             System.out.println( "-------- ARES ------- \n");
//             System.out.println( "--------------------- \n");
//             Player player1 = new Player("toto");
//             System.out.print("\nVeuilez choisir la taille de votre plateau : ");
//             int size = sc.nextInt();
//             sc.nextLine();
//             Board board = new Board(size);
//             board.generateBoard();
//             Position pos1 = board.getIslands().get(0).get(0);
//             //Position pos2 = board.getIslands().get(0).get(1);

//             /* Ajout des ressources */
//             player1.addResource(Wood, 10);
//             player1.addResource(Ore, 10);
//             player1.addResource(Warrior, 10);
//             player1.addResource(Sheep, 10);
//             player1.addResource(Wheat, 10);

//             /* Placement d'une armée */
//             player1.showRessources();
//             System.out.println("Achat d'une armée");
//             board.buildArmy(player1, pos1);

//             /* Ajout de warrior dans l'armée */
//             player1.showRessources();
//             System.out.println("Achat d'un guerrier");
//             // Mettre 5 warriors dans l'armée
//             ((Army) board.getTile(pos1).getBuilding()).addWarrior(5);
//             // Transformer l'armée en camp
//             board.upgradeArmy(player1,pos1);

            
//             /* Acheter 5 warriors */
//             player1.showRessources();
//             System.out.println("Achat de 5 guerriers");
//             player1.add5Warrior();
            



//             /* échange des ressources*/
//             System.out.println("Echange de ressources sans port");
//             System.out.println(player1.toString());
//             player1.showRessources();
//             player1.exchangeRessources("Wood","Sheep");
//             player1.showRessources();

//             // Achat d'une arme secrete -> J'ai fais la classe faut faire une fonction pour acheter une arme secrète
//             player1.buySecretWeapon();
//             player1.showRessources();


//             // Affichage des batiments
//             player1.showBuilding();

//             // Affichage des tuiles possédées
//             board.displayTilesByOwner(player1);

//         } finally{
//             sc.close();
//         }

//     }
// }
