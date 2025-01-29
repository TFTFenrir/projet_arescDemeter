package game_util;

import java.util.*;

public class Main {

    public static void main(String[] args) throws InputMismatchException {

        Scanner sc = new Scanner(System.in);
        // boolean gameEnded = false;

        try{
                System.out.print("Entrer un entier correspondant à la taille de votre plateau : ");
                int size = sc.nextInt();
                Board board = new Board(size);
                board.generateBoard();
                board.displayBoard();

        } catch (InputMismatchException e){
            
            System.out.println("La valeur entrée n'est pas correcte.");

        } catch(){
            
        }
        
        finally {

            sc.close();

        }

    }
    
}