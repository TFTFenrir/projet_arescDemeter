package game_util;

import java.util.*;

public class Main {

    public static void main(String[] args) throws InputMismatchException {

        Scanner sc = new Scanner(System.in);
        // boolean gameEnded = false;

        try{    
                System.out.print("Bienvenue dans notre Projet !!!!\n\n");

                System.out.print("Choisissez un nom pour le joueur 1 : ");
                String namePLayer1 = sc.nextLine();

                System.out.print("Choisissez un nom pour le joueur 2 : ");
                String namePLayer2 = sc.nextLine();

                /* Création des joueurs */
                Player player1 = new Player(namePLayer1);
                Player player2 = new Player(namePLayer2);

                /* Création du plateau */
                System.out.print("\n" + namePLayer1 + ", " + namePLayer2 + " veuilez choisir la taille de votre plateau : ");
                int size = sc.nextInt();
                Board board = new Board(size);
                board.generateBoard();
                board.displayBoard();

            
                

        } catch (InputMismatchException e){
            
            System.out.println("La valeur entrée n'est pas correcte.");

        } finally {

            sc.close();

        }

    }
    
}