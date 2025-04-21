package game_util.actions;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import game_util.tile.aquatique.Sea;
import game_util.tile.sea.*;

import java.io.*;

public class BuildArmyActionTest {

    BuildArmyAction action;
    Board board;
    Player player;
    Wood wood;
    Wheat wheat;
    Sheep sheep;
    Warrior warrior;
    Position pos;
    Terrestrial terrestrial;

    @BeforeEach
    public void before() {
        action = new BuildArmyAction();
        board = new Board(2);
        player = new Player("player1");
        wood = new Wood();
        wheat = new Wheat();
        sheep = new Sheep();
        warrior = new Warrior();
        pos = new Position(0, 0);
        terrestrial = new Terrestrial(null, "Terrestrial");
        board.putTile(pos, terrestrial); // On place une case terrestre à la position
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(wood, 1);
        player.addResource(wheat, 1);
        player.addResource(sheep, 1);
        player.addResource(warrior, 1);
        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedNotEnoughResources() {
        player.addResource(wood, 1);
        player.addResource(wheat, 0); // Pas assez de blé
        player.addResource(sheep, 1);
        player.addResource(warrior, 1);
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAt() {
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testCanBeExecutedAtNotTerrestrial() {
        Sea sea = new Sea();
        board.putTile(pos, sea);
        assertFalse(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testCanBeExecutedAtWithOwner() {
        board.setTileOwner(pos, new Player("other"));
        assertFalse(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        player.addResource(wood, 1);
        player.addResource(wheat, 1);
        player.addResource(sheep, 1);
        player.addResource(warrior, 1);

        action.execute(board, player, pos);

        System.setOut(originalOut);
        String expectedOutput = player.getName() + " a construit une armée à la position " + pos;
        assertTrue(outContent.toString().contains(expectedOutput));
    }

    @Test
    public void testExecuteFail() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        // Pas assez de ressources
        player.addResource(wood, 0);
        player.addResource(wheat, 0);
        player.addResource(sheep, 1);
        player.addResource(warrior, 1);

        action.execute(board, player, pos);

        System.setOut(originalOut);
        String expectedOutput = "Impossible de construire une armée à la position " + pos;
        assertTrue(outContent.toString().contains(expectedOutput));
    }

    @Test
    public void testToString() {
        assertEquals("Construire une armée (1 guerrier, 1 bois, 1 mouton, 1 blé)", action.toString());
    }
}
