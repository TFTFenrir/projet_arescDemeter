package game_util;

import game_util.tile.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

public class BoardTest {

    @Test
    public void testGetSize() {
        Board board = new Board(3);
        assertEquals(3, board.getSize());
    }

    @Test
    public void testNumbersOfTilesSea() {
        Board board = new Board(3);
        assertEquals(6, board.numbersOfTilesSea());
    }

    @Test
    public void testNumbersOfTileNotSea() {
        Board board = new Board(3);
        assertEquals(3, board.numbersOfTileNotSea());
    }

    @Test
    public void testPutTile() {
        Board board = new Board(3);
        Tile tile = new Field();
        Position pos = new Position(1, 1);
        board.putTile(pos, tile);
        assertEquals(tile, board.getTile(pos));
    }

    @Test
    public void testGetTile() {
        Board board = new Board(3);
        Tile tile = new Forest();
        Position pos = new Position(2, 2);
        board.putTile(pos, tile);
        assertEquals(tile, board.getTile(pos));
    }

    @Test
    public void testIsValidPositionOfTile() {
        Board board = new Board(3);
        Position pos = new Position(1, 1);
        board.putTile(pos, new Sea());
        assertTrue(board.isValidPositionOfTile(pos));
        board.putTile(new Position(1, 2), new Field());
        assertTrue(board.isValidPositionOfTile(pos));
        board.putTile(new Position(1, 1), new Field());
        assertTrue(board.isValidPositionOfTile(pos));
    }

    @Test
    public void testChoiceTerrestrialTile() {
        Board board = new Board(5);
        Tile tile = board.choiceTerrestrialTile();
        assertTrue(tile instanceof Field || tile instanceof Forest || tile instanceof Mountain || tile instanceof Pasture);
    }

    @Test
    public void testGenerateListOfTilesTerrestrial() {
        Board board = new Board(3);
        Tile[] tiles = board.generateListOfTilesTerrestrial();
        assertEquals(3, tiles.length);
        int terrestrialCount = 0;
        for (Tile tile : tiles) {
            if (tile instanceof Terrestrial) {
                terrestrialCount++;
            }
        }
        assertEquals(3, terrestrialCount);
    }

    @Test
    public void testFillBoard() {
        Board board = new Board(3);
        board.fillBoard();
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) { 
                assertEquals(board.getTile(new Position(i, j)) instanceof Sea, true);
            }
        }
    }

    @Test
    public void testGenerateBoard() {
        Board board = new Board(3);
        assertTrue(board.generateBoard());
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                assertNotNull(board.getTile(new Position(i, j)));
            }
        }
    }
}
