package game_util.building;

import game_util.*;
import game_util.resource.*;
import game_util.tile.*;
import game_util.tile.terrestre.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class FarmTest {

    private Farm farm;
    private Player player;
    private Board board;
    private Position position;
    private Tile forestTile;
    private Resource ore;
    private Resource wood;

    @BeforeEach
    public void before() {
        farm = new Farm();
        player = new Player("TestPlayer");
        board = new Board(5);
        position = new Position(2, 2);
        forestTile = new Forest();
        ore = new Ore();
        wood = new Wood();
        board.putTile(position, forestTile);

    }
    
    @Test 
    public void testConstructor() {
        assertEquals("Farm", farm.getName());
        assertEquals(1, farm.getSize());
        assertEquals(1, farm.getMultiplicatorResource());
    }

    @Test
    public void testGetName() {
        assertEquals("Farm", farm.getName());
    }

    @Test
    public void testGetSize() {
        assertEquals(1, farm.getSize());
    }

    @Test
    public void testGetMultiplicatorResource() {
        assertEquals(1, farm.getMultiplicatorResource());
    }

    @Test 
    public void testEvolveToExploitation() {
        assertEquals(1, farm.getSize());
        assertEquals(1, farm.getMultiplicatorResource());
        farm.evolveToExploitation();
        assertEquals(2, farm.getSize());
        assertEquals(2, farm.getMultiplicatorResource());
    }

    @Test
    public void testCanBuildAt() {
        assertTrue(farm.canBuildAt(board, position));
        forestTile.setOwner(player);
        assertFalse(farm.canBuildAt(board, position));
    }

    @Test 
        public void testCanBuild() {
        player.addResource(ore, 1);
        player.addResource((wood), 1);
        assertTrue(farm.canBuild(player));
    }

}
