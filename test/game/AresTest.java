import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import game_util.*;
import game_util.actions.*;
import game_util.resource.*;
import game_util.building.*;
import game.Ares; // Ensure the Ares class is imported from the correct package

public class AresTest {

    private Ares ares;
    private Player player;
    public Board board;

    @BeforeEach
    public void setUp() {
        int size = 5;
        int nbPlayers = 2;
        ares = new Ares(size, nbPlayers);
        player = new Player("Player1");
        this.board = new Board(size);
        this.board.generateBoard();
    }

    @Test
    public void testChooseObjective() {
        String objective = ares.chooseObjective();
        assertNotNull(objective, "Objective should not be null");
        assertTrue(objective.contains("Conquérir") || objective.contains("Construire") || objective.contains("Capturer") || objective.contains("Avoir"),
                "Objective should match one of the predefined objectives");
    }

    @Test
    public void testGetActions() {
        Actions[] actions = ares.getActions();
        assertNotNull(actions, "Actions array should not be null");
        assertEquals(8, actions.length, "There should be 8 actions available");
    }

    @Test
    public void testCanBuySecretWeapon() {
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        assertTrue(ares.canBuySecretWeapon(player), "Player should be able to buy a secret weapon");

        player.removeResource(new Ore(), 1);
        assertFalse(ares.canBuySecretWeapon(player), "Player should not be able to buy a secret weapon without enough resources");
    }

    @Test
    public void testBuySecretWeapon() {
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        ares.buySecretWeapon(player);
        assertEquals(1, player.getAllResources().getOrDefault(new SecretWeapon(), 0), "Player should have one secret weapon");
    }

    @Test
    public void testIsInRangeOfWarrior() {
        Position posWarrior = new Position(0, 0);
        Position posEnemy = new Position(1, 1);
        assertTrue(ares.isInRangeOfWarrior(player, posWarrior, posEnemy), "Enemy should be in range of the warrior");
    }

    @Test
    public void testIsInRangeOfArmy() {
        Position posArmy = new Position(0, 0);
        Position posEnemy = new Position(2, 2);
        assertTrue(ares.isInRangeOfArmy(player, posArmy, posEnemy), "Enemy should be in range of the army");
    }

    @Test
    public void testNumberOfDicesThrows() {
        Position pos = new Position(0, 0);
        Camp camp = new Camp();
        camp.addWarrior(5);
        this.board.getTile(pos).setBuilding(camp);
        assertEquals(2, ares.numberofDicesThrows(player, pos, this.board), "Number of dice throws should be 2 for 5 warriors");
    }

    @Test
    public void testThrowDices() {
        Position pos = new Position(0, 0);
        Camp camp = new Camp();
        camp.addWarrior(3);
        this.board.getTile(pos).setBuilding(camp);
        int result = ares.throwDices(player, pos);
        assertTrue(result >= 1 && result <= 18, "Dice result should be within valid range");
    }

    @Test
    public void testCompareDices() {
        Position posPlayer = new Position(0, 0);
        Position posEnemy = new Position(1, 1);
        Camp campPlayer = new Camp();
        Camp campEnemy = new Camp();
        campPlayer.addWarrior(3);
        campEnemy.addWarrior(3);
        this.board.getTile(posPlayer).setBuilding(campPlayer);
        this.board.getTile(posEnemy).setBuilding(campEnemy);
        this.board.getTile(posEnemy).setOwner(new Player("Enemy"));
        assertDoesNotThrow(() -> ares.compareDices(player, posPlayer, posEnemy), "Dice comparison should not throw exceptions");
    }

    @Test
    public void testAttack() {
        Position posPlayer = new Position(0, 0);
        Position posEnemy = new Position(1, 1);
        Camp campPlayer = new Camp();
        Camp campEnemy = new Camp();
        campPlayer.addWarrior(3);
        campEnemy.addWarrior(3);
        this.board.getTile(posPlayer).setBuilding(campPlayer);
        this.board.getTile(posEnemy).setBuilding(campEnemy);
        this.board.getTile(posEnemy).setOwner(new Player("Enemy"));
        assertDoesNotThrow(() -> ares.attack(player, posPlayer, posEnemy), "Attack should not throw exceptions");
    }

    @Test
    public void testCalculateScore() {
        player.addScore(0);
        ares.calculateScore(player);
        assertTrue(player.getScore() >= 0, "Player score should be calculated correctly");
    }

    @Test
    public void testIsWinner() {
        Player winner = ares.isWinner();
        assertNull(winner, "Initially, there should be no winner");
    }
}
