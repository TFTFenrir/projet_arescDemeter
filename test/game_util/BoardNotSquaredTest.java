package game_util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import game_util.tile.*;
import game_util.tile.terrestre.*;
import game_util.tile.aquatique.*;

public class BoardNotSquaredTest {

    private BoardNotSquared board;

    @BeforeEach
    public void setUp() {
        board = new BoardNotSquared(5, 5); // Initialisation par défaut
    }

    @Test
    public void testConstructor() {
        BoardNotSquared customBoard = new BoardNotSquared(5, 10);
        assertEquals(5, customBoard.getWidth());
        assertEquals(10, customBoard.getHeight());
    }

    @Test
    public void testNumbersOfTilesSea() {
        BoardNotSquared customBoard = new BoardNotSquared(6, 9);
        assertEquals((6 * 9 * 2) / 3, customBoard.numbersOfTilesSea());
    }

    @Test
    public void testNumbersOfTileNotSea() {
        BoardNotSquared customBoard = new BoardNotSquared(6, 9);
        assertEquals((6 * 9) - ((6 * 9 * 2) / 3), customBoard.numbersOfTileNotSea());
    }

    @Test
    public void testPutAndGetTile() {
        Position pos = new Position(2, 3);
        Tile tile = new Field();
        board.putTile(pos, tile);
        assertEquals(tile, board.getTile(pos));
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
        Tile tile = board.choiceTerrestrialTile();
        assertTrue(tile instanceof Field || tile instanceof Forest || tile instanceof Mountain || tile instanceof Pasture);
    }

    @Test
    public void testGenerateListOfTilesTerrestrial() {
        Tile[] tiles = board.generateListOfTilesTerrestrial();
        assertEquals(board.numbersOfTileNotSea(), tiles.length);
        for (Tile tile : tiles) {
            assertTrue(tile instanceof Terrestrial);
        }
    }

    @Test
    public void testFillBoard() {
        board.fillBoard();
        for (int i = 0; i < board.getWidth(); i++) {
            for (int j = 0; j < board.getHeight(); j++) {
                assertTrue(board.getTile(new Position(i, j)) instanceof Sea);
            }
        }
    }

    @Test
    public void testGenerateBoard() {
        board.generateBoard(); // Ensure the board is generated
        int seaCount = 0;
        int terrestrialCount = 0;
        for (int i = 0; i < board.getWidth(); i++) {
            for (int j = 0; j < board.getHeight(); j++) {
                Tile tile = board.getTile(new Position(i, j));
                if (tile instanceof Sea) {
                    seaCount++;
                } else if (tile instanceof Terrestrial) {
                    terrestrialCount++;
                }
            }
        }
        assertEquals(board.numbersOfTilesSea(), seaCount);
        assertEquals(board.numbersOfTileNotSea(), terrestrialCount);
    }
}
