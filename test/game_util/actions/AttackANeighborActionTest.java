package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.tile.terrestre.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class AttackANeighborActionTest {

    private AttackANeighborAction action;
    private Board board;
    private Player player1;
    private Player player2;
    private Position attackerPos;
    private Position defenderPos;

    @BeforeEach
    public void before() {
        action = new AttackANeighborAction();
        board = new Board(5);
        player1 = new Player("Player1");
        player2 = new Player("Player2");

        attackerPos = new Position(2, 2);
        board.putTile(attackerPos, new Field());
        board.setTileOwner(attackerPos, player1);
        Army attackerArmy = new Army();
        attackerArmy.setNbWarrior(5);
        board.setTileBuilding(attackerPos, attackerArmy);

        defenderPos = new Position(2, 3);
        board.putTile(defenderPos, new Field());
        board.setTileOwner(defenderPos, player2);
        Army defenderArmy = new Army();
        defenderArmy.setNbWarrior(3);
        board.setTileBuilding(defenderPos, defenderArmy);
    }

    @Test
    public void testCanBeExecuted() {
        assertTrue(action.canBeExecuted(player1));
    }

    @Test
    public void testCanBeExecutedAtValidPosition() {
        assertTrue(action.canBeExecutedAt(board, attackerPos, player1));
    }

    @Test
    public void testCanBeExecutedAtInvalidPosition() {
        Position invalidPos = new Position(0, 0);
        board.putTile(invalidPos, new Field());
        assertFalse(action.canBeExecutedAt(board, invalidPos, player1));
    }

    @Test
    public void testExecuteSuccessfulAttack() {
        
    }

    @Test
    public void testExecuteFailedAttack() {
        
    }

    @Test
    public void testToString() {
        assertEquals("Attack a neighbor", action.toString());
    }
}
