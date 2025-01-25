package game_util;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean gameEnded = false;
        int size = sc.nextInt();
        Board board = new Board(size);
        
        board.generateBoard();
        
        
        
        while (!gameEnded){


        }
    }
}