package game_util;

import game_util.tile.Tile;

public class Board{

    private int size;
    private Tile[][] board;

    public Board(int size){
        this.size = size;
        board = new Tile[size][size];
    }

    public int numbersOfTilesSea(){
        return ((this.size * this.size)*2)/3;
    }

    public int numbersOfTileNotSea(){
        return (this.size * this.size)/3;
    }
    

    
    
}