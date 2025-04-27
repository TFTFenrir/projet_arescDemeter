package game;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Ore;
import game_util.resource.Thief;
import game_util.resource.Wheat;
import game_util.resource.Wood;
import game_util.tile.Tile;
import game_util.tile.terrestre.Field;


public class DemeterTest {


    private Demeter demeter;
    private Player player;
    private Board board;
    private int nbThiefs = 3; // Nombre de voleurs à tester


    @BeforeEach
    public void setUp() {
        int width = 5;
        int height = 5;
        int nbPlayers = 2;
        demeter = new Demeter(width, height, nbPlayers, nbThiefs);
        player = new Player("Player1");
        this.board = new Board(width,height);
        this.board.generateBoard();
    }


    @Test
    public void testGetNbThiefs() {
        assertEquals(3, demeter.getNbThiefs(), "Le nombre de voleurs initial devrait être 3.");
    }


    @Test
    public void testCanBuyThief() {
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        player.addResource(new Wheat(), 1);


        assertTrue(demeter.canBuyThief(player), "Le joueur devrait pouvoir acheter un voleur.");
    }


    @Test
    public void testBuyThief() {
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        player.addResource(new Wheat(), 1);


        demeter.buyThief(player);


        assertEquals(2, demeter.getNbThiefs(), "Le nombre de voleurs restants devrait être 2.");
        assertEquals(1, player.getQuantityOfResource(new Thief()), "Le joueur devrait avoir 1 voleur.");
    }


@Test
public void testPlayATurn() {
    Position pos = new Position(0, 0);

    // Initialiser la case (très important)
    demeter.getBoard().putTile(pos, new Field());

    player.addResource(new Ore(), 1);
    player.addResource(new Wood(), 1);

    demeter.buildFarm(player, pos);

    assertNotNull(player.getAllBuildings(), "Le joueur devrait avoir une ferme construite.");
}



    @Test
    public void testIsWinner() {
        demeter.addPlayer(player);
        player.addScore(12);
        assertEquals(player, demeter.isWinner(), "Le joueur devrait être déclaré gagnant avec 12 points.");
    }
}
