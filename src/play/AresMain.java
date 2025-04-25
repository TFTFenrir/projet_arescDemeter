package play;

import game.Ares;
import java.util.*;

public class AresMain {
    
    public static void main(String[] args) {
        // Initialisation du jeu
        try (Scanner sc = new Scanner(System.in)) {
            
            /**
             * appeler le début de la méthode startGame() ci dessus pour initialiser un jeu Ares
             * conforme à ce qu'à demander l'utilisateur car on ne peut pas appeler ares.startGame() sinon
             * (ne sait pas ce qu'est ares)
             */
            System.out.println("-------------------------");
            System.out.println("Bienvenue dans Ares !");
            System.out.println("-------------------------");

            System.out.println("Entrez le nombre de joueurs : ");
            int nbPlayers = sc.nextInt();

            System.out.println("Entrez la taille du plateau : ");
            int size = sc.nextInt();

            Ares ares = new Ares(size, nbPlayers);
            ares.setObjective(ares.getObjective());

            System.out.println("Voici l'objectif du jeu : ");
            System.out.println(ares.getObjective());
            

        }
    }

}
