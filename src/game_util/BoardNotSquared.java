package game_util;

import game_util.building.*;
import game_util.resource.*;
import game_util.tile.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;
import java.util.*;

/**
 * Classe pour représenter le plateau du jeu avec des dimensions personnalisées
 */
public class BoardNotSquared {
    
    /**
     * Attributs de la classe
     */
    private int width;
    private int height;
    private Tile[][] board;
    public static final int[][] DIRECTION = { {-1, -1}, {-1, 0}, {-1, 1}, {0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1} };

    /**
     * Constructeur de la classe
     * @param width la largeur du plateau
     * @param height la hauteur du plateau
     * Le plateau n'est pas carré, il a des dimensions personnalisées
     */
    public BoardNotSquared(int width, int height) {
        this.width = width;
        this.height = height;
        this.board = new Tile[width][height];
    }

    /**
     * Calculer le nombre de tuiles de type mer dans le plateau
     * @return le nombre de tuiles de type mer dans le plateau
     */
    public int numbersOfTilesSea(){
        return ((this.width * this.height)*2)/3;
    }
    
    /**
     * Calculer le nombre de tuiles de type autre que mer dans le plateau
     * @return le nombre de tuiles de type autre que mer dans le plateau
     */
    public int numbersOfTileNotSea(){
        return (this.width * this.height) - numbersOfTilesSea() ;
    }

    /**
     * Placer une tuile dans le plateau
     * @param pos la position de la tuile
     * @param tile la tuile à placer
     */
    public void putTile(Position pos, Tile tile){
        this.board[pos.getX()][pos.getY()] = tile;
    }

    /**
     * Obtenir une tuile dans le plateau
     * @param pos la position de la tuile
     * @return la tuile dans le plateau
     */
    public Tile getTile(Position pos){
        return this.board[pos.getX()][pos.getY()];
    }

    /**
     * Obtenir la largeur du plateau
     * @return la largeur du plateau
     */
    public int getWidth(){
        return this.width;
    }

    /**
     * Obtenir la hauteur du plateau
     * @return la hauteur du plateau
     */
    public int getHeight(){
        return this.height;
    }

    /**
     * Afficher le plateau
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
     * Vérifier si la position de la tuile est valide
     * @param pos la position de la tuile
     * @return true si la position est valide, sinon false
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
    * Choisir une tuile terrestre au hasard parmi un ensemble prédéfini
    * @return une tuile terrestre choisie au hasard (Champ, Forêt, Montagne, ou Prairie)
    */
    public Tile choiceTerrestrialTile() {
        Random alea = new Random();
        int choice = alea.nextInt(4); // Correspond au nombre de types de tuile différentes (compris entre 0 et 3)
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
     * Générer une liste de tuiles terrestres à placer dans le plateau
     * @return la liste de tuiles terrestres à placer dans le plateau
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
     * Générer le plateau
     * @return true si le plateau généré est valide, sinon false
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
     * Générer le plateau
     * @return true si le plateau généré est valide, sinon false
     */
    public boolean generateBoard() {
        Tile[] tiles = this.generateListOfTilesTerrestrial();
        int index = 0;
        this.fillBoard(); // Remplir d'abord le plateau avec des tuiles Sea
        while (index < tiles.length) {
            int x = (int) (Math.random() * this.width);
            int y = (int) (Math.random() * this.height);
            Position pos = new Position(x, y);
            // Vérifie si la case est déjà occupée par une tuile terrestre
            if (this.board[x][y] instanceof Sea) { // Ne remplace que la mer
                this.board[x][y] = tiles[index++];
                if (!(this.isValidPositionOfTile(pos))){ // Si la tuile placée n'a pas de voisin
                    // Trouver une case voisine disponible
                    int attempts = 0;
                    boolean placed = false;
                    while ((!placed && attempts < 8)) {
                        int choiceDir = (int) (Math.random() * 8);
                        int newX = x + DIRECTION[choiceDir][0];
                        int newY = y + DIRECTION[choiceDir][1];
                            if (newX >= 0 && newX < this.width && newY >= 0 && newY < this.height) {
                                if (this.board[newX][newY] instanceof Sea) { // Vérifie si c'est bien une case maritime
                                Tile tile = this.choiceTerrestrialTile();
                                this.board[newX][newY] = tile;
                                index++;   
                                placed = true;
                        }
                    }
                    attempts++;
                }
                if (!placed) {
                    this.board[x][y] = new Sea(); // On remet la mer si le placement est impossible
                    continue; // Reprend le `while` sans incrémenter l'index
                }
            }
            index++;
        }
    }
    return true;
    }
}