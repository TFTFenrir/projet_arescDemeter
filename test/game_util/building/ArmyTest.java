package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.Forest;
import game_util.tile.terrestre.Terrestrial;

public class ArmyTest {

    private Army army;
    private Player player;
    private Board board;
    private Position position;
    private Terrestrial forestTile;

    @BeforeEach
    public void setUp() {
        army = new Army(1, 1, "Army");
        player = new Player("TestPlayer");
        board = new Board(5);
        position = new Position(2, 2);
        forestTile = new Forest();
        board.putTile(position, forestTile);
    }

    @Test
    public void testGetNbWarrior() {
        assertEquals(1, army.getNbWarrior());
    }

    @Test
    public void testAddWarrior() {
        army.addWarrior();
        assertEquals(2, army.getNbWarrior());
    }

    @Test
    public void testVerifyNbWarrior() {
        assertTrue(army.verifyNbWarrior());
        for (int i = 0; i < 5; i++) {
            army.addWarrior();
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
    public void testCanBuildArmyDuringTheGame() {
        // Map<Resource, Integer> resources = new HashMap<>();
        // resources.put(new Warrior(), 12);
        // resources.put(new Wood(), 40);
        // resources.put(new Wheat(), 33);
        // resources.put(new Sheep(), 18);

        // player.getAllResources();
        // assertTrue(army.canBuildArmyDuringTheGame(player));

        // resources.put(new Warrior(), 0);
        // player.getAllResources();
        // assertFalse(army.canBuildArmyDuringTheGame(player));
        // TODO

    }

    @Test
    public void testCanBuildAt() {
        assertTrue(army.canBuildAt(board, position));

        forestTile.setOwner(player);
        assertFalse(army.canBuildAt(board, position));
    }
}

