package game_util.actions;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import game_util.*;
import game_util.resource.*;
import java.io.*;

public class Add5WarriorToTheStockActionTest {

    Add5WarriorToTheStockAction action;
    Board board;
    Player player;
    Ore ore;
    Wheat wheat;
    Sheep sheep;
    Warrior warrior;
    Position pos;

    @BeforeEach
    public void before() {
        action = new Add5WarriorToTheStockAction();
        board = new Board(2,2);
        player = new Player("player1");
        ore = new Ore();
        wheat = new Wheat();
        sheep = new Sheep();
        warrior = new Warrior();
        pos = new Position(0, 0); // Initialize position
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(ore, 2);
        player.addResource(wheat, 1);
        player.addResource(sheep, 2);
        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedNotEnoughOre() {
        player.addResource(ore, 1);
        player.addResource(wheat, 1);
        player.addResource(sheep, 2);
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedNotEnoughWheat() {
        player.addResource(ore, 2);
        player.addResource(wheat, 0);
        player.addResource(sheep, 2);
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedNotEnoughSheep() {
        player.addResource(ore, 2);
        player.addResource(wheat, 1);
        player.addResource(sheep, 1);
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAtAlwaysTrue() {
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        player.addResource(ore, 2);
        player.addResource(wheat, 1);
        player.addResource(sheep, 2);

        assertEquals(2, player.getQuantityOfResource(ore));
        assertEquals(1, player.getQuantityOfResource(wheat));
        assertEquals(2, player.getQuantityOfResource(sheep));

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        action.execute(board, player, pos);

        System.setOut(originalOut);
        String output = outContent.toString().trim();

        assertTrue(output.contains("player1 a ajouté 5 guerriers au stock !"));
        assertEquals(5, player.getWarriorCount());
    }

    @Test
    public void testExecuteNotEnoughResources() {

        player.clearAllResources();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        action.execute(board, player, pos);

        System.setOut(originalOut);
        String output = outContent.toString().trim();

        assertTrue(output.contains("player1 n'a pas assez de ressources pour ajouter 5 guerriers au stock !"));
        assertEquals(0, player.getWarriorCount());
    }

    @Test
    public void testToString() {
        assertEquals("Ajouter 5 Warrior au stock (2 Ore, 1 Wheat, 2 Sheep)", action.toString());
    }

    @Test
    public void testExecuteRemovesCorrectResources() {
        player.addResource(ore, 3);
        player.addResource(wheat, 2);
        player.addResource(sheep, 3);

        action.execute(board, player, pos);

        assertEquals(1, player.getQuantityOfResource(ore));
        assertEquals(1, player.getQuantityOfResource(wheat));
        assertEquals(1, player.getQuantityOfResource(sheep));
    }

    @Test
    public void testExecuteDoesNotAddWarriorsIfNotEnoughResources() {
        player.addResource(ore, 1);
        player.addResource(wheat, 1);
        player.addResource(sheep, 1);

        action.execute(board, player, pos);

        assertEquals(0, player.getWarriorCount());
    }
}
