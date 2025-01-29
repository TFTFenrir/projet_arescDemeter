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
        if (this.board[pos.getX()][pos.getY()] instanceof Aquatique){
            return true;
        }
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
    public Tile[] generateListOfTilesTerrestrial(){
        Tile[] tiles = new Tile[this.size * this.size];
        int nbTerre = this.numbersOfTileNotSea();
        for (int i = 0; i < nbTerre ; i++){
            tiles[i] = choiceTerrestrialTile();
        }
        return tiles;
    }
    
    /**
     * generate the board
     * @return true if the board generated is valid, else false
     */
    public boolean fillBoard(){
        Tile sea = new Sea();
        for (int i = 0; i < this.size; i++){
            for (int j = 0; j < this.size; j++){
                this.board[i][j] = sea;
            }
        }
        return true;
    }

    /**
     * generate the board
     * @return true if the board generated is valid, else false
     */
    public boolean generateBoard(){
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
        Tile[] tiles = this.generateListOfTilesTerrestrial();
        int index = 0;
        this.fillBoard();
        while(index != tiles.length){
            int x = (int)(Math.random() * this.size) + 1;
            int y = (int)(Math.random() * this.size) + 1;
            Position pos = new Position(x,y);
            this.board[x][y] = tiles[index++];
            if (!(this.isValidPositionOfTile(pos))){
                int choiceDir = (int)(Math.random() * 8) + 1;
                int [] dirChosen = direction[choiceDir];
                while ((dirChosen[0] < 0 || dirChosen[1] < 0))
                this.board[dirChosen[0]][dirChosen[1]] = tiles[index++];
            }
        }
        return true;
}       
            // FINIR cette fonction absoluement, pour faire simple faut que tu regarde si choiceDir est bien dans le tableau sinon tu en prends une autre 

}
