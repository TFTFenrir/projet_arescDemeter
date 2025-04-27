package game_util.actions;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import game_util.*;
import game_util.building.*;
import game_util.tile.terrestre.*;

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
        board = new Board(5,5);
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
        player1.addBuilding(attackerArmy, 1);
        player2.addBuilding(defenderArmy, 1);
    }

    @Test
    public void testCanBeExecuted() {
        assertTrue(action.canBeExecuted(player1, board));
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
        AttackANeighborAction.forcedChoice = 0; // Choisir automatiquement le premier voisin
    
        Army attackerArmy = (Army) board.getTile(attackerPos).getBuilding();
        attackerArmy.setNbWarrior(10);
        action.execute(board, player1, attackerPos);
    
        AttackANeighborAction.forcedChoice = null; // Reset pour ne pas impacter d'autres tests
    
        assertTrue(((Army) board.getTile(attackerPos).getBuilding()).getNbWarrior() >= 1 && ((Army) board.getTile(attackerPos).getBuilding()).getNbWarrior() <= 10);
        assertEquals(2, ((Army) board.getTile(defenderPos).getBuilding()).getNbWarrior());
    }
    

    @Test
    public void testExecuteFailedAttack() {
        AttackANeighborAction.forcedChoice = 0; // Choisir automatiquement le premier voisin
    
        Army attackerArmy = (Army) board.getTile(attackerPos).getBuilding();
        attackerArmy.setNbWarrior(3); // Set a lower number of warriors for the attacker to ensure they lose
        Army defenderArmy = (Army) board.getTile(defenderPos).getBuilding();
        defenderArmy.setNbWarrior(10); // Set a higher number of warriors for the defender
    
        action.execute(board, player1, attackerPos);
    
        AttackANeighborAction.forcedChoice = null; // Reset pour ne pas impacter d'autres tests
    
        assertEquals(2, ((Army) board.getTile(attackerPos).getBuilding()).getNbWarrior());
        assertTrue(((Army) board.getTile(defenderPos).getBuilding()).getNbWarrior() >= 1 && ((Army) board.getTile(defenderPos).getBuilding()).getNbWarrior() <= 10);
    }

    @Test
    public void testToString() {
        assertEquals("Attaquer un voisin", action.toString());
    }
}