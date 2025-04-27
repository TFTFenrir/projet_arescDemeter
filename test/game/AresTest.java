package game;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import game_util.*;
import game_util.actions.*;
import game_util.resource.*;
import game_util.building.*;

public class AresTest {

    private Ares ares;
    private Player player;
    public Board board;

    @BeforeEach
    public void setUp() {
        int height = 5;
        int width = 5;
        int nbPlayers = 2;
        ares = new Ares(width, height, nbPlayers);
        player = new Player("Player1");
        this.board = new Board(width, height);
        this.board.generateBoard();

        ares.board = this.board;         // important : synchroniser les boards
        ares.players.add(player);         // important : rattacher le joueur au jeu
        ares.setObjective(ares.chooseObjective());  // important : éviter les NPE sur objective
    }

    @Test
    public void testChooseObjective() {
        String objective = ares.chooseObjective();
        assertNotNull(objective, "L'objectif ne doit pas être nul");
        assertTrue(objective.contains("Conquérir") || objective.contains("Construire") || objective.contains("Capturer") || objective.contains("Avoir"),
                "L'objectif doit correspondre à l'un des objectifs prédéfinis");
    }

    @Test
    public void testGetActions() {
        Actions[] actions = ares.getActions();
        assertNotNull(actions, "Le tableau d'actions ne doit pas être nul");
        assertEquals(10, actions.length, "Il doit y avoir 10 actions disponibles");
    }

    @Test
    public void testCanBuySecretWeapon() {
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        assertTrue(ares.canBuySecretWeapon(player), "Le joueur doit pouvoir acheter une arme secrète");

        player.removeResource(new Ore(), 1);
        assertFalse(ares.canBuySecretWeapon(player), "Le joueur ne doit pas pouvoir acheter une arme secrète sans suffisamment de ressources");
    }

    @Test
    public void testBuySecretWeapon() {
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        ares.buySecretWeapon(player);
        assertEquals(1, player.getAllResources().getOrDefault(new SecretWeapon(), 0), "Le joueur doit avoir une arme secrète");
    }

    @Test
    public void testIsInRangeOfWarrior() {
        Position posWarrior = new Position(0, 0);
        Position posEnemy = new Position(1, 1);
        assertTrue(ares.isInRangeOfWarrior(player, posWarrior, posEnemy), "L'ennemi doit être à portée du guerrier");
    }

    @Test
    public void testIsInRangeOfArmy() {
        Position posArmy = new Position(0, 0);
        Position posEnemy = new Position(2, 2);
        assertTrue(ares.isInRangeOfArmy(player, posArmy, posEnemy), "L'ennemi doit être à portée de l'armée");
    }

    @Test
    public void testNumberOfDicesThrows() {
        Position pos = new Position(0, 0);
        Camp camp = new Camp();
        camp.addWarrior(5);
        this.board.getTile(pos).setBuilding(camp);
        assertEquals(2, ares.numberofDicesThrows(player, pos, this.board), "Le nombre de lancers de dés doit être de 2 pour 5 guerriers");
    }

    @Test
    public void testThrowDices() {
        Position pos = new Position(0, 0);
        Camp camp = new Camp();
        camp.addWarrior(3);
        this.board.getTile(pos).setBuilding(camp);
        int result = ares.throwDices(player, pos);
        assertTrue(result >= 1 && result <= 18, "Le résultat des dés doit être dans une plage valide");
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
        assertDoesNotThrow(() -> ares.compareDices(player, posPlayer, posEnemy), "La comparaison des dés ne doit pas lever d'exceptions");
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
        assertDoesNotThrow(() -> ares.attack(player, posPlayer, posEnemy), "L'attaque ne doit pas lever d'exceptions");
    }

    @Test
    public void testCalculateScore() {
        player.addScore(0);
        ares.calculateScore(player);
        assertTrue(player.getScore() >= 0, "Le score du joueur doit être calculé correctement");
    }

    @Test
    public void testIsWinner() {
        Player winner = ares.isWinner();
        assertNull(winner, "Au début de la partie, il ne doit pas y avoir de gagnant car aucune condition de victoire ne peut être remplie.");
    }
}
