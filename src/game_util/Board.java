package game_util;

import java.util.Random;

import game_util.tile.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;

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
        return (this.size * this.size) - numbersOfTilesSea() ;
    }

    /**
     * put a tile in the board
     * @param pos the position of the tile
     * @param tile the tile to put in the board
     */
    public void putTile(Position pos, Tile tile){
        this.board[pos.getX()][pos.getY()] = tile;
    }

    /**
     * get a tile in the board
     * @param pos the position of the tile
     * @return the tile in the board
     */
    public Tile getTile(Position pos){
        return this.board[pos.getX()][pos.getY()];
    }

    /**
     * get the size of the board
     * @return the size of the board
     */
    public int getSize(){
        return this.size;
    }

    /**
     * display the board
     */
    public void displayBoard(){
        for (int i = 0; i < this.size; i++){
            for (int j = 0; j < this.size; j++){
                System.out.print(" | ");
                this.board[i][j].displayTile();
                // System.out.print(this.board[i][j].getBuilding().displayBuilding());
                // System.out.print(this.board[i][j].getOwner().displayPlayer());

            }
            System.out.print(" |");
            System.out.println();
        }
    }

    /**
     * check if the position of the tile is valid
     * @param pos the position of the tile
     * @return true if the position of the tile is valid, else false
     */
    public boolean isValidPositionOfTile(Position pos){
        if (this.board[pos.getX()][pos.getY()] instanceof Aquatique){
            return true;
        }
        int[][] direction = {
            {-1, -1},
            {-1, 0},
            {-1, 1},
            {0, 1},
            {1, 1},
            {1, 0},
            {1, -1},
            {0, -1}
        };
        for (int[] direc : direction){
            int dx = direc[0] + pos.getX();
            int dy = direc[1] + pos.getY();
            if (dx >= 0 && dx < this.size && dy >= 0 && dy < this.size){
                if (this.board[dx][dy] instanceof Terrestrial){
                     return true;
                }
            }
        }
        return false;
    }

    /**
    * Chooses a random terrestrial tile from a predefined set of tile types.
    * @return a randomly chosen terrestrial tile (Field, Forest, Mountain, or Pasture)
    */
    public Tile choiceTerrestrialTile() {
        Random alea = new Random();
        int choice = alea.nextInt(4); // Correspond au nombre de types de tile différentes (compris entre 0 et 3)
        if (choice == 0) {
            return new Field();
        } else if (choice == 1) {
            return new Forest();
        } else if (choice == 2) {
            return new Mountain();
        } else {
            return new Pasture();
        }
    }
    //Doit être reconsidéré car elle peut être mieux écrite


    /**
     * generate a list of tiles to put in the board after
     * @return the list of tiles to put in the board
     */
    public Tile[] generateListOfTiles(){
        Tile[] tiles = new Tile[this.size * this.size];
        int nbSea = this.numbersOfTilesSea();
        //int nbNotSea = this.numbersOfTileNotSea(); certainly not useful
        for (int i = 0; i < nbSea; i++){
            tiles[i] = new Sea();
        }
        for (int i = nbSea; i < this.size * this.size; i++){
            tiles[i] = choiceTerrestrialTile();
        }
        return tiles;
    }

    /**
     * shuffle the list of tiles to put in the board
     * @param tiles the list of tiles to shuffle
     */
    public void shuffleTiles(Tile[] tiles){
        for (int i = 0; i < tiles.length; i++){
            int random = (int)(Math.random() * tiles.length);
            Tile temp = tiles[i];
            tiles[i] = tiles[random];
            tiles[random] = temp;
        }
    }
    
    /**
     * generate the board
     * @return true if the board generated is valid, else false
     */
    public boolean fillBoard(){
        Tile[] tiles = generateListOfTiles();
        shuffleTiles(tiles);
        int index = 0;
        for (int i = 0; i < this.size; i++){
            for (int j = 0; j < this.size; j++){
                this.board[i][j] = tiles[index++];
            }
        }
        return true;
    }

    /**
     * generate the board
     * @return true if the board generated is valid, else false
     */
    public boolean generateBoard(){
        while (true) {
            boolean validBoard = true;
            this.fillBoard();
            for (int i = 0;i<this.size;i++){
                for (int j = 0; j<this.size;j++){
                    Position pos = new Position(i, j);
                    if (!(this.isValidPositionOfTile(pos))){
                        validBoard = false;
                        i = this.size;
                        j = this.size;
                    }
                }
            }
            if (validBoard){
                return true;
            }
        }
    }
}