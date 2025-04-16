package game_util.actions;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import game_util.*;
import game_util.resource.*;
import game_util.actions.*;
import java.io.*;

public class Add5WarriorToTheStockActionTest {

    /**
     * attributes of the class
     */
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
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(ore,2);
        player.addResource(wheat,2);
        player.addResource(sheep,2);
        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedNotEnoughResources() {
        player.addResource(ore,1);
        player.addResource(wheat,1);
        player.addResource(sheep,1);
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAt() {
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        player.addResource(ore,2);
        player.addResource(wheat,2);
        player.addResource(sheep,2);
        action.execute(board, player, pos);
        System.setOut(originalOut);
        assertEquals(outContent.toString().trim(), "player1 a ajouté 5 guerriers au stock !");
    }

    @Test
    public void testExecuteNotEnoughResources() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        player.addResource(ore,1);
        player.addResource(wheat,1);
        player.addResource(sheep,1);
        action.execute(board, player, pos);
        System.setOut(originalOut);
        assertEquals(outContent.toString().trim(), "player1 n'a pas assez de ressources pour ajouter 5 guerriers au stock !");
    }
    
    @Test
    public void testToString() {
        assertEquals("Ajouter 5 guerriers au stock (2 minerais, 1 blé, 2 moutons)", action.toString());
    }

}
