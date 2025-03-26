package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.*;
import game_util.tile.terrestre.*;

public class ArmyTest {

    private Army army;
    private Player player;
    private Board board;
    private Position position;
    private Tile forestTile;

    @BeforeEach
    public void before() {
        army = new Army();
        player = new Player("TestPlayer");
        board = new Board(5);
        position = new Position(2, 2);
        forestTile = new Forest();
        board.putTile(position, forestTile);
    }

    @Test
    public void testConstructor() {
        assertEquals(1, army.getSize());
        assertEquals(1, army.getMultiplicatorResource());
        assertEquals("Army", army.getName());
    }

    @Test
    public void testGetName() {
        assertEquals("Army", army.getName());
    }

    @Test
    public void testGetSize() {
        assertEquals(1, army.getSize());
    }

    @Test
    public void testGetMultiplicatorResource() {
        assertEquals(1, army.getMultiplicatorResource());
    }

    @Test
    public void testGetNbWarrior() {
        assertEquals(1, army.getNbWarrior());
    }

    @Test
    public void testAddWarrior() {
        assertEquals(1, army.getNbWarrior());
        army.addWarrior(1);
        assertEquals(2, army.getNbWarrior());
    }

    @Test
    public void testVerifyNbWarrior() {
        assertTrue(army.verifyNbWarrior());
        for (int i = 0; i < 5; i++) {
            army.addWarrior(1);
        }
        assertFalse(army.verifyNbWarrior());
    }

    @Test
    public void testEvoluteToCamp() {
        army.evoluteToCamp();
        assertEquals("Camp", army.getName());
        assertEquals(2, army.getMultiplicatorResource());
    }

    @Test
    public void testCanBuild() {
        Warrior warrior = new Warrior();
        Wood wood = new Wood();
        Wheat wheat = new Wheat();
        Sheep sheep = new Sheep();
        assertFalse(army.canBuild(player));
        player.addResource(warrior, 100);
        player.addResource(wood, 100);
        player.addResource(wheat, 100);
        player.addResource(sheep, 100);
        assertTrue(army.canBuild(player));
    }

    @Test
    public void testCanBuildAt() {
        assertTrue(army.canBuildAt(board, position));
        forestTile.setOwner(player);
        assertFalse(army.canBuildAt(board, position));
    }
}

