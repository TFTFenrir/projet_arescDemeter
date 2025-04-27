package game_util;

import game_util.tile.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;
import java.util.*;

/**
 * Classe pour représenter le plateau du jeu avec des dimensions personnalisées
 */
public class BoardNotSquared {
    
    /**
     * Class attributes
     */
    private int width;
    private int height;
    private Tile[][] board;
    public static final int[][] DIRECTION = { {-1, -1}, {-1, 0}, {-1, 1}, {0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1} };

    /**
     * Class constructor
     * @param width the width of the board
     * @param height the height of the board
     * The board is not square, it has custom dimensions
     */
    public BoardNotSquared(int width, int height) {
        this.width = width;
        this.height = height;
        this.board = new Tile[width][height];
    }

    /**
     * Calculate the number of sea tiles on the board
     * @return the number of sea tiles on the board
     */
    public int numbersOfTilesSea(){
        return ((this.width * this.height)*2)/3;
    }
    
    /**
     * Calculate the number of tiles other than sea on the board
     * @return the number of tiles other than sea on the board
     */
    public int numbersOfTileNotSea(){
        return (this.width * this.height) - numbersOfTilesSea() ;
    }

    /**
     * Place a tile on the board
     * @param pos the position of the tile
     * @param tile the tile to place
     */
    public void putTile(Position pos, Tile tile){
        this.board[pos.getX()][pos.getY()] = tile;
    }

    /**
     * Get a tile from the board
     * @param pos the position of the tile
     * @return the tile on the board
     */
    public Tile getTile(Position pos){
        return this.board[pos.getX()][pos.getY()];
    }

    /**
     * Get the width of the board
     * @return the width of the board
     */
    public int getWidth(){
        return this.width;
    }

    /**
     * Get the height of the board
     * @return the height of the board
     */
    public int getHeight(){
        return this.height;
    }

    /**
     * Display the board
     */
    public void displayBoard() {
        for (int i = 0;i< this.width/2;i++){
            System.out.print("      ");
        }
        System.out.println("BOARD");
        for (int i = 0; i < this.width; i++) {
            for (int j = 0; j < this.height; j++) {
                System.out.print("┏━━━━━━━━");
            }
            System.out.println("┓");
            for (int j = 0; j < this.height; j++) {
                System.out.print("┃ ");
                this.board[i][j].displayTile();
                this.board[i][j].displayBuilding();
                this.board[i][j].displayOwner();
                System.out.print(" ");
            }
            System.out.println("┃");
            for (int j = 0; j < this.height; j++) {
                System.out.print("┗━━━━━━━━");
            }
            System.out.println("┛");
        }
    }

    /**
     * Check if the position of the tile is valid
     * @param pos the position of the tile
     * @return true if the position is valid, otherwise false
     */
    public boolean isValidPositionOfTile(Position pos){
        if (this.board[pos.getX()][pos.getY()] instanceof Aquatique){
            return true;
        }
        for (int[] direc : DIRECTION){
            int dx = direc[0] + pos.getX();
            int dy = direc[1] + pos.getY();
            if (dx >= 0 && dx < this.width && dy >= 0 && dy < this.height){
                if (this.board[dx][dy] instanceof Terrestrial){
                     return true;
                }
            }
        }
        return false;
    }

    /**
    * Choose a random terrestrial tile from a predefined set
    * @return a randomly chosen terrestrial tile (Field, Forest, Mountain, or Pasture)
    */
    public Tile choiceTerrestrialTile() {
        Random alea = new Random();
        int choice = alea.nextInt(4); // Corresponds to the number of different tile types (between 0 and 3)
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

    /**
     * Generate a list of terrestrial tiles to place on the board
     * @return the list of terrestrial tiles to place on the board
     */
    public Tile[] generateListOfTilesTerrestrial(){
        int nbTerre = this.numbersOfTileNotSea();
        Tile[] tiles = new Tile[nbTerre];
        for (int i = 0; i < nbTerre ; i++){
            tiles[i] = choiceTerrestrialTile();
        }
        return tiles;
    }

    /**
     * Fill the board with sea tiles
     * @return true if the board is successfully filled, otherwise false
     */
    public boolean fillBoard(){
        for (int i = 0; i < this.width; i++){
            for (int j = 0; j < this.height; j++){
                this.board[i][j] = new Sea();
            }
        }
        return true;
    }

    /**
     * Generate the board
     * @return true if the generated board is valid, otherwise false
     */
    public boolean generateBoard() {
        Tile[] tiles = this.generateListOfTilesTerrestrial();
        int index = 0;
        this.fillBoard(); // Remplir d'abord tout en mer
    
        while (index < tiles.length) {
            int x = (int) (Math.random() * this.width);
            int y = (int) (Math.random() * this.height);
            Position pos = new Position(x, y);
    
            // Placer seulement sur une case Sea
            if (this.board[x][y] instanceof Sea) {
                this.board[x][y] = tiles[index];
    
                if (!this.isValidPositionOfTile(pos)) {
                    // Si la case n'a pas de voisins, essayer de replacer la tuile ailleurs
                    boolean placed = false;
                    int attempts = 0;
    
                    while (!placed && attempts < 8) {
                        int dir = (int) (Math.random() * 8);
                        int newX = x + DIRECTION[dir][0];
                        int newY = y + DIRECTION[dir][1];
    
                        if (newX >= 0 && newX < this.width && newY >= 0 && newY < this.height) {
                            if (this.board[newX][newY] instanceof Sea) {
                                this.board[newX][newY] = tiles[index];
                                this.board[x][y] = new Sea(); // Remettre l'ancienne case en mer
                                placed = true;
                            }
                        }
                        attempts++;
                    }
    
                    if (!placed) {
                        // Si on n'a pas réussi à replacer, laisser la tuile actuelle
                    }
                }
    
                index++; // Incrémenter seulement après avoir utilisé UNE tuile
            }
        }
        return true;
    }

    /**
     * get the tiles of the board that belong to a specific player
     * @param owner the player whose tiles we want to get
     * @return the tiles of the board that belong to a specific player
     */
    public List<Position> getTilesByOwner(Player owner) {
        List<Position> tilesByOwner = new ArrayList<>();
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (owner == null) {
                    if (!(this.board[i][j] instanceof Sea)) {
                        if (board[i][j].getOwner() == null) {
                            tilesByOwner.add(new Position(i, j));
                        }
                    }
                } else {
                    if (board[i][j].getOwner() != null && board[i][j].getOwner().equals(owner)) {
                        tilesByOwner.add(new Position(i, j));
                    }
                }
            }
        }
        return tilesByOwner;
    }
}