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
        board = new Board(2);
        player = new Player("player1");
        ore = new Ore();
        wheat = new Wheat();
        sheep = new Sheep();
        warrior = new Warrior();
        pos = new Position(0, 0); // Initialise la position (utile même si pas utilisée)
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(ore, 2);
        player.addResource(wheat, 1);
        player.addResource(sheep, 2);
        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedNotEnoughOre() {
        player.addResource(ore, 1); // Pas assez de minerai
        player.addResource(wheat, 1);
        player.addResource(sheep, 2);
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedNotEnoughWheat() {
        player.addResource(ore, 2);
        player.addResource(wheat, 0); // Pas de blé
        player.addResource(sheep, 2);
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAtAlwaysTrue() {
        // Cette action ne dépend pas de la position donc doit toujours retourner true
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        player.addResource(ore, 2);
        player.addResource(wheat, 1);
        player.addResource(sheep, 2);

        assertEquals(2, player.getAllResources().getOrDefault(ore, 0));
        assertEquals(1, player.getAllResources().getOrDefault(wheat, 0));
        assertEquals(2, player.getAllResources().getOrDefault(sheep, 0));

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
        player.addResource(ore, 1);
        player.addResource(wheat, 1);
        player.addResource(sheep, 1);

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
        assertEquals("Ajouter 5 guerriers au stock (2 minerais, 1 blé, 2 moutons)", action.toString());
    }
}
