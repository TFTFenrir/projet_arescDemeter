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
        this.board = new Tile[size][size];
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


    
    public void putTile(Position pos, Tile tile){
        this.board[pos.getX()][pos.getY()] = tile;
    }


    public Tile getTile(Position pos){
        return this.board[pos.getX()][pos.getY()];
    }

    public int getSize(){
        return this.size;
    }

    public Tile[][] displayBoard(){
        for (int i = 0; i < this.size; i++){
            for (int j = 0; j < this.size; j++){
                System.out.print(this.board[i][j].displayTile());
                System.out.print(this.board[i][j].getBuilding().displayBuilding());
                System.out.print(this.board[i][j].getOwner().displayPlayer());

            }
            System.out.println();
        }
    }
    public 
    
}