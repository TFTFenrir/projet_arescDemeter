package game_util;

import game_util.tile.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;
import game_util.building.*;
import game_util.Player;
import game_util.resource.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class BoardTest {

    private Board board;
    private Field field;

    @BeforeEach
    public void before() {
        board = new Board(3);
        field = new Field();
    }

    @Test
    public void testGetSize() {
        assertEquals(3, board.getSize());
    }

    @Test
    public void testNumbersOfTilesSea() {
        assertEquals(6, board.numbersOfTilesSea());
    }

    @Test
    public void testNumbersOfTileNotSea() {
        assertEquals(3, board.numbersOfTileNotSea());
    }

    @Test
    public void testPutTile() {
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        assertEquals(field, board.getTile(pos));
    }

    @Test
    public void testGetTile() {
        Position pos = new Position(2, 2);
        board.putTile(pos, field);
        assertEquals(field, board.getTile(pos));
    }

    @Test
    public void testIsValidPositionOfTile() {
        Position pos = new Position(1, 1);
        board.putTile(pos, new Sea());
        assertTrue(board.isValidPositionOfTile(pos));
        board.putTile(new Position(1, 2), new Field());
        assertTrue(board.isValidPositionOfTile(pos));
        board.putTile(new Position(1, 1), new Field());
        assertTrue(board.isValidPositionOfTile(pos));
    }

    @Test
    public void testChoiceTerrestrialTile() {
        Board board5 = new Board(5); // Besoin d'une taille différente
        Tile tile = board5.choiceTerrestrialTile();
        assertTrue(tile instanceof Field || tile instanceof Forest || tile instanceof Mountain || tile instanceof Pasture);
    }

    @Test
    public void testGenerateListOfTilesTerrestrial() {
        Tile[] tiles = board.generateListOfTilesTerrestrial();
        assertEquals(3, tiles.length);
        int terrestrialCount = 0;
        for (Tile tile : tiles) {
            if (tile instanceof Terrestrial) {
                terrestrialCount++;
            }
        }
        assertEquals(3, terrestrialCount);
    }

    @Test
    public void testFillBoard() {
        board.fillBoard();
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) { 
                assertTrue(board.getTile(new Position(i, j)) instanceof Sea);
            }
        }
    }

    @Test
    public void testGenerateBoard() {
        assertTrue(board.generateBoard());
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                assertNotNull(board.getTile(new Position(i, j)));
            }
        }
    }
    @Test
    public void testDisplayBoard() {
        board.fillBoard();
        assertDoesNotThrow(() -> board.displayBoard());
    }

    @Test
    public void testSetTileOwner() {
        Position pos = new Position(1, 1);
        Player player = new Player("Player1");
        board.putTile(pos, field);
        board.setTileOwner(pos, player);
        assertEquals(player, board.getTile(pos).getOwner());
    }

    @Test
    public void testSetTileBuilding() {
        Position pos = new Position(1, 1);
        Building building = new Farm();
        board.putTile(pos, field);
        board.setTileBuilding(pos, building);
        assertEquals(building, board.getTile(pos).getBuilding());
    }

    @Test
    public void testGetTilesByOwner() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        board.setTileOwner(pos, player);
        List<Position> tiles = board.getTilesByOwner(player);
        assertTrue(tiles.contains(pos));
    }

    @Test
    public void testDisplayTilesByOwner() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        board.setTileOwner(pos, player);
        assertDoesNotThrow(() -> board.displayTilesByOwner(player));
    }

    @Test
    public void testBuildFarm() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        player.addResource(new Wood(), 1);
        player.addResource(new Ore(), 1);
        board.buildFarm(player, pos);
        assertTrue(board.getTile(pos).getBuilding() instanceof Farm);
    }

    @Test
    public void testUpgradeFarm() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        player.addResource(new Wood(), Exploitation.nbMinToBuildExploitationWood);
        player.addResource(new Wheat(), Exploitation.nbMinToBuildExploitationWheat);
        player.addResource(new Sheep(), Exploitation.nbMinToBuildExploitationSheep);
        board.buildFarm(player, pos);
        board.upgradeFarm(player, pos);
        assertTrue(board.getTile(pos).getBuilding() instanceof Exploitation);
    }

    @Test
    public void testBuildArmy() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        player.addResource(new Wood(), Army.nbMinToBuildArmyWood);
        player.addResource(new Wheat(), Army.nbMinToBuildArmyWheat);
        player.addResource(new Sheep(), Army.nbMinToBuildArmySheep);
        player.addResource(new Warrior(), Army.nbMinToBuildArmyWarrior);
        assertTrue(board.buildArmy(player, pos));
        assertTrue(board.getTile(pos).getBuilding() instanceof Army);
    }

    @Test
    public void testBuildPort() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, new Sea());
        player.addResource(new Sheep(), Port.nbMinSheepToBuildPort);
        player.addResource(new Wood(), Port.nbMinWoodToBuildPort);
        assertTrue(board.buildPort(player, pos));
        assertTrue(board.getTile(pos).getBuilding() instanceof Port);
    }

    @Test
    public void testUpgradeArmy() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        player.addResource(new Wood(), Camp.nbMinToBuildCampWood);
        player.addResource(new Ore(), Camp.nbMinToBuildCampOre);
        board.buildArmy(player, pos);
        board.upgradeArmy(player, pos);
        assertTrue(board.getTile(pos).getBuilding() instanceof Camp);
    }

    @Test
    public void testGetIslands() {
        board.fillBoard();
        board.putTile(new Position(0, 0), field);
        board.putTile(new Position(0, 1), new Forest());
        List<List<Position>> islands = board.getIslands();
        assertEquals(1, islands.size());
    }

    @Test
    public void testGetIslandsByOwner() {
        Player player = new Player("Player1");
        board.fillBoard();
        Position pos = new Position(0, 0);
        board.putTile(pos, field);
        board.setTileOwner(pos, player);
        List<List<Position>> islands = board.getIslandsByOwner(player);
        assertEquals(1, islands.size());
        assertTrue(islands.get(0).contains(pos));
    }

    @Test
    public void testCountOfWarriorInCampOrInArmyByPlayer() {
        Player player = new Player("Player1");
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        Army army = new Army();
        army.addWarrior(1); // Adding 1 warrior to the army
        board.setTileOwner(pos, player);
        board.setTileBuilding(pos, army);
        assertEquals(1, board.countOfWarriorInCampOrInArmyByPlayer(player));
    }

    @Test
    public void testGetNeighborsWithinRange() {
        Position pos = new Position(1, 1);
        board.putTile(pos, field);
        List<Position> neighbors = board.getNeighborsWithinRange(pos, 1);
        assertEquals(8, neighbors.size());
    }

    @Test
    public void testGetPlayers() {
        Player player1 = new Player("Player1");
        Player player2 = new Player("Player2");
        board.putTile(new Position(0, 0), field);
        board.putTile(new Position(1, 1), new Forest());
        board.setTileOwner(new Position(0, 0), player1);
        board.setTileOwner(new Position(1, 1), player2);
        List<Player> players = board.getPlayers();
        assertTrue(players.contains(player1));
        assertTrue(players.contains(player2));
    }
}
