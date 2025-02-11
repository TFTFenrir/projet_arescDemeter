package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.*;

public class ArmyTest {

    @BeforeEach
    public void setUp() {
        Building army = new Army();
        Player player = new Player("TestPlayer");
        Board board = new Board(5);
        Position position = new Position(2, 2);
        Position forestTile = new Forest();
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
        Warrior warrior = new Warrior();
        Wood wood = new Wood();
        Wheat wheat = new Wheat();
        Sheep sheep = new Sheep();
        assertFalse(army.canBuildArmyDuringTheGame(player));
        player.addResource(warrior, 100);
        player.addResource(wood, 100);
        player.addResource(wheat, 100);
        player.addResource(sheep, 100);
        assertTrue(army.canBuildArmyDuringTheGame(player));
    }

    @Test
    public void testCanBuildAt() {
        assertTrue(army.canBuildAt(board, position));

        forestTile.setOwner(player);
        assertFalse(army.canBuildAt(board, position));
    }
}

