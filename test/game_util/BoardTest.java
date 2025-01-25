package game_util;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.Board;
import src.game_util.tile.aquatique.Sea;

public class BoardTest {

    @Test void numbersOfTilesSeaTest(){
        Board board = new Board(3);
        assertEquals(6, board.numbersOfTilesSea());
    }

    @Test void numbersOfTileNotSeaTest(){
        Board board = new Board(3);
        assertEquals(3, board.numbersOfTileNotSea());
    }

    @Test void getNumbersOfTiles(){
        Board board = new Board(3);
        assertEquals(9, board.numbersOfTiles());
    }

    @Test void putTileTest(){
        Board board = new Board(3);
        board.putTile(new Position(0, 0), new Sea());
        assertEquals(new Sea(), board.getTile(new Position(0, 0)));
    }

    @Test void getTileTest(){
        Board board = new Board(3);
        board.putTile(new Position(0, 0), new Sea());
        assertEquals(new Sea(), board.getTile(new Position(0, 0)));
    }

    @Test void getSizeTest(){
        Board board = new Board(3);
        assertEquals(3, board.getSize());
    }

    @Test void displayBoardTest() {
        Board board = new Board(3);
        board.putTile(new Position(0, 0), new Sea());
        board.putTile(new Position(0, 1), new Land());
        board.putTile(new Position(0, 2), new Sea());
        board.putTile(new Position(1, 0), new Land());
        board.putTile(new Position(1, 1), new Sea());
        board.putTile(new Position(1, 2), new Land());
        board.putTile(new Position(2, 0), new Sea());
        board.putTile(new Position(2, 1), new Land());
        board.putTile(new Position(2, 2), new Sea());
        String expectedDisplay = 
            "Sea Land Sea\n" +
            "Land Sea Land\n" +
            "Sea Land Sea\n";
        assertEquals(expectedDisplay, board.displayBoard());
    }

    @Test void isValidPositionOfTileTest() {
        Board board = new Board(3);
        assertTrue(board.isValidPositionOfTile(new Position(0, 0)));
        assertTrue(board.isValidPositionOfTile(new Position(2, 2)));
        assertFalse(board.isValidPositionOfTile(new Position(3, 3)));
        assertFalse(board.isValidPositionOfTile(new Position(-1, 0)));
    }

    @Test void shuffleTilesTest() {
        Board board = new Board(3);
        board.shuffleTiles(board.generateListOfTiles());
        int seaCount = 0;
        int landCount = 0;
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.getTile(new Position(i, j)) instanceof Sea) {
                    seaCount++;
                } else {
                    landCount++;
                }
            }
        }
        assertEquals(6, seaCount);
        assertEquals(3, landCount);
    }

    @Test void generateListOfTilesTest() {
        Board board = new Board(3);
        board.generateListOfTiles();
        int seaCount = 0;
        int landCount = 0;
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.getTile(new Position(i, j)) instanceof Sea) {
                    seaCount++;
                } else {
                    landCount++;
                }
            }
        }
        assertEquals(6, seaCount);
        assertEquals(3, landCount);
    }

    @Test void generateBoardTest() {
        Board board = new Board(3);
        board.generateBoard();
        int seaCount = 0;
        int landCount = 0;
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.getTile(new Position(i, j)) instanceof Sea) {
                    seaCount++;
                } else {
                    landCount++;
                }
            }
        }
        assertEquals(6, seaCount);
        assertEquals(3, landCount);
    }

}
