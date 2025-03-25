package game_util;

import game_util.tile.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;
import java.lang.reflect.Field;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private Board board;
    private Field field;

    @BeforeEach
    public void before() {
        board = new Board(3);
        field = new Field();
    }

    @Test
    public void testGetSize() {
        assertEquals(3, board.getSize());
    }

    @Test
    public void testNumbersOfTilesSea() {
        assertEquals(6, board.numbersOfTilesSea());
    }

    @Test
    public void testNumbersOfTileNotSea() {
        assertEquals(3, board.numbersOfTileNotSea());
    }

    @Test
    public void testPutTile() {
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        assertEquals(field, board.getTile(pos));
    }

    @Test
    public void testGetTile() {
        Position pos = new Position(2, 2);
        board.putTile(pos, field);
        assertEquals(field, board.getTile(pos));
    }

    @Test
    public void testIsValidPositionOfTile() {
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
        Board board5 = new Board(5); // Besoin d'une taille différente
        Tile tile = board5.choiceTerrestrialTile();
        assertTrue(tile instanceof Field || tile instanceof Forest || tile instanceof Mountain || tile instanceof Pasture);
    }

    @Test
    public void testGenerateListOfTilesTerrestrial() {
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
        board.fillBoard();
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) { 
                assertTrue(board.getTile(new Position(i, j)) instanceof Sea);
            }
        }
    }

    @Test
    public void testGenerateBoard() {
        assertTrue(board.generateBoard());
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                assertNotNull(board.getTile(new Position(i, j)));
            }
        }
    }
}
