package game_util.game;

import game_util.Board;

public class Game {
    
    private Board board;

    public Game(int size){
        this.board = new Board(size);
    }

    public Board getBoard(){
        return this.board;
    }

    

}
