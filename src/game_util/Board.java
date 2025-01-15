package game_util;

import game_util.tile.Tile;

/**
 * class to represent the board of the game
 */
public class Board{
    
    /**
     * attributes of the class
     */
    private int size;
    private Tile[][] board;
    
    /**
     * constructor of the class
     * @param size the size of the board
     * the board is a square
     */
    public Board(int size){
        this.size = size;
        board = new Tile[size][size];
    }

    /**
     * calculate the number of tiles of type sea in the board
     * @return the number of tiles of type sea in the board
     */
    public int numbersOfTilesSea(){
        return ((this.size * this.size)*2)/3;
    }
    
    /**
     * calculate the number of tiles of different type than sea in the board
     * @return the number of tiles of different type than sea in the board
     */
    public int numbersOfTileNotSea(){
        return (this.size * this.size)/3;
    }
    

    
    
}