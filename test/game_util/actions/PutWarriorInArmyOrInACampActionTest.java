package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.terrestre.Field;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PutWarriorInArmyOrInACampActionTest {

    private PutWarriorInArmyOrInACampAction action;
    private Player player;
    private Board board;
    private Position armyPosition;

    @BeforeEach
    public void before() {
        action = new PutWarriorInArmyOrInACampAction();
        player = new Player("TestPlayer");
        board = new Board(5,5);

        // Setup army
        armyPosition = new Position(2, 2);
        board.putTile(armyPosition, new Field());
        board.setTileOwner(armyPosition, player);
        Army army = new Army();
        army.setNbWarrior(3); // Initial warriors in the army
        board.setTileBuilding(armyPosition, army);

        // Add warriors to the player
        player.addResource(new Warrior(), 10);
    }

    @Test
    public void testCanBeExecutedWithEnoughWarriors() {
        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedWithoutEnoughWarriors() {
        player.removeResource(new Warrior(), 9); // Remove all but one warrior
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAtValidPosition() {
        assertTrue(action.canBeExecutedAt(board, armyPosition, player));
    }

    @Test
    public void testCanBeExecutedAtInvalidPosition() {
        Position invalidPosition = new Position(0, 0);
        board.putTile(invalidPosition, new Field());
        assertFalse(action.canBeExecutedAt(board, invalidPosition, player));
    }

    @Test
    public void testExecuteSuccess() {
        action.execute(board, player, armyPosition);

        Army army = (Army) board.getTile(armyPosition).getBuilding();

        // Vérifie que le guerrier a été ajouté à l'armée
        assertEquals(4, army.getNbWarrior());

        // Vérifie que le joueur a perdu un guerrier
        assertEquals(9, player.getQuantityOfResource(new Warrior()));
    }

    @Test
    public void testExecuteFailureDueToMaxWarriors() {
        Army army = (Army) board.getTile(armyPosition).getBuilding();
        army.setNbWarrior(Army.nbMaxForAnArmy); // Set max warriors

        action.execute(board, player, armyPosition);

        // Vérifie que le nombre de guerriers dans l'armée n'a pas changé
        assertEquals(Army.nbMaxForAnArmy, army.getNbWarrior());

        // Vérifie que le joueur n'a pas perdu de guerrier
        assertEquals(10, player.getQuantityOfResource(new Warrior()));
    }

    @Test
    public void testExecuteFailureDueToInvalidPosition() {
        Position invalidPosition = new Position(0, 0);
        board.putTile(invalidPosition, new Field());

        action.execute(board, player, invalidPosition);

        // Vérifie que le joueur n'a pas perdu de guerrier
        assertEquals(10, player.getQuantityOfResource(new Warrior()));
    }

    @Test
    public void testExecuteFailureDueToNotEnoughWarriors() {
        player.removeResource(new Warrior(), 10); // Remove all warriors

        action.execute(board, player, armyPosition);

        Army army = (Army) board.getTile(armyPosition).getBuilding();

        // Vérifie que le nombre de guerriers dans l'armée n'a pas changé
        assertEquals(3, army.getNbWarrior());

        // Vérifie que le joueur n'a pas perdu de guerrier
        assertEquals(0, player.getQuantityOfResource(new Warrior()));
    }

    @Test
    public void testToString() {
        assertEquals("Mettre un warrior dans une armée ou dans un camp", action.toString());
    }
}
