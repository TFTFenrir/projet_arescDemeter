package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import game_util.resource.*;
import game_util.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;


public class PortTest {

    private Port port;
    private Board board;
    private Player player;
    private Forest forest;
    private Mountain mountain;
    private Pasture pasture;
    private Farm farm;
    private Army army;
    private Sea sea;
    private Position pos1;
    private Position pos2;
    private Resource wood;
    private Resource sheep;

    @BeforeEach
    public void before() {
        port = new Port();
        board = new Board(10);
        player = new Player("player");
        forest = new Forest();
        mountain = new Mountain();
        sea = new Sea();
        pasture = new Pasture();
        farm = new Farm();
        army = new Army();
        wood = new Wood();
        pos1 = new Position(0, 0);
        pos2 = new Position(0, 1);
        sheep = new Sheep();
    }
    
    @Test 
    public void testConstructor (){
        Port port = new Port();
        assertEquals("Port", port.getName());
        assertEquals(1, port.getSize());
        assertEquals(1, port.getMultiplicatorResource());
    }

    @Test 
    public void testGetName(){
        Port port = new Port();
        assertEquals("Port", port.getName());
    }

    @Test 
    public void testGetSize(){
        Port port = new Port();
        assertEquals(1, port.getSize());
    }

    @Test 
    public void testGetMultiplicatorResource(){
        Port port = new Port();
        assertEquals(1, port.getMultiplicatorResource());
    }

    @Test 
    public void hasTwoBuildingsOnSameIsland(){
        Port port = new Port();
        Board board = new Board(10);
        Player player = new Player("player");
        Forest forest = new Forest();
        Mountain mountain = new Mountain();
        Farm farm = new Farm();
        Army army = new Army();
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(0, 1);
        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);
        board.getTile(pos1).setOwner(player);
        board.getTile(pos2).setOwner(player);
        assertTrue(port.hasTwoBuildingsOnSameIsland(board, player));
    }

    @Test 
    public void hasTwoBuildingsOnEveryIslands() {
        Forest forest2 = new Forest();
        Mountain mountain2 = new Mountain();
        Farm farm2 = new Farm();
        Army army2 = new Army();
        Position pos3 = new Position(8, 9);
        Position pos4 = new Position(9, 9);
        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);
        board.getTile(pos1).setOwner(player);
        board.getTile(pos2).setOwner(player);
        board.putTile(pos3, forest2);
        board.putTile(pos4, mountain2);
        board.setTileBuilding(pos3, army2);
        board.setTileBuilding(pos4, farm2);
        board.getTile(pos3).setOwner(player);
        board.getTile(pos4).setOwner(player);
        assertTrue(port.hasTwoBuildingsOnEveryIslands(board, player));
    }

    @Test 
    public void testHasPort() {
        Position pos1 = new Position(3, 3);
        Position pos2 = new Position(2, 3);
        Position pos3 = new Position(2, 4);
        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.putTile(pos3, sea);
        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, port);
        assertTrue(port.hasPort(board, player));
    }

    @Test 
    public void testHasNotPort() {
        Position pos1 = new Position(3, 3);
        Position pos2 = new Position(2, 3);
        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);
        assertFalse(port.hasPort(board, player));
    }

    @Test
    public void canBuildPortOnIsland(){
        player.addResource(wood, 1);
        assertFalse(port.canBuildPortWithResources(player));
    }

    @Test 
    public void canBuildPortWithResources() {
        player.addResource(sheep,2);
        assertFalse(port.canBuildPortWithResources(player));
        player.addResource(wood, 1);
        assertTrue(port.canBuildPortWithResources(player));
    }

    @Test 
    public void isAquaticTileNextTo(){
        board.putTile(pos1, mountain);
        board.putTile(pos2, sea);
        assertTrue(port.isAquaticTileNextTo(board, pos1));
    }

    @Test 
    public void isAquaticTileNextToFalse(){
        board.putTile(pos1, mountain);
        board.putTile(pos2, forest);
        assertFalse(port.isAquaticTileNextTo(board, pos1));
    }

    @Test
    public void canBuildAt(){
        board.putTile(pos1, forest);
        board.putTile(pos2, sea);
        assertTrue(port.canBuildAt(board, pos1));
        assertFalse(port.canBuildAt(board, pos2));
    }

    @Test 
    public void canBuildPort() {
        Position pos3 = new Position(0, 1);
        Position pos4 = new Position(1, 1);

        player.addResource(wood, 100);
        player.addResource(sheep, 200);

        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.putTile(pos3, pasture);
        board.putTile(pos4, sea);

        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        // Ne pas définir de propriétaire pour pos3

        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);

        // Ajout des assertions pour chaque condition
        assertTrue(port.canBuildPortOnIsland(board, player), "canBuildPortOnIsland failed");
        assertTrue(port.canBuildPortWithResources(player), "canBuildPortWithResources failed");
        assertTrue(port.isAquaticTileNextTo(board, pos3), "isAquaticTileNextTo failed");
        assertTrue(port.canBuildAt(board, pos3), "canBuildAt failed");

        assertTrue(port.canBuild(board, player, pos3));
        assertFalse(port.canBuild(board, player, pos4));
    }

    @Test 
    public void canBuildPortOnAnotherIsland() {
        
        Board board = new Board(10);
        Player player = new Player("player");
        
        /**
         * Initialize the first island where we can build a port
         */

        Port port = new Port();
        Army army = new Army();
        Farm farm = new Farm();

        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(1, 0);
        Position pos3 = new Position(0, 1);
        Position pos4 = new Position(1, 1);

        Forest forest = new Forest();
        Mountain mountain = new Mountain();
        Pasture pasture = new Pasture();
        Sea sea = new Sea();

        player.addResource(new Wood(), 100);
        player.addResource(new Sheep(), 200);

        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.putTile(pos3, pasture);
        board.putTile(pos4, sea);

        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        // Don't define an owner for pos3

        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);

        // Add assertions for each condition
        assertTrue(port.canBuildPortOnIsland(board, player), "canBuildPortOnIsland failed");
        assertTrue(port.canBuildPortWithResources(player), "canBuildPortWithResources failed");
        assertTrue(port.isAquaticTileNextTo(board, pos3), "isAquaticTileNextTo failed");
        assertTrue(port.canBuildAt(board, pos3), "canBuildAt failed");

        assertTrue(port.canBuild(board, player, pos3));
        assertFalse(port.canBuild(board, player, pos4));



        /**
         * Initialize the second island where we can build a port
         */

        Position pos5 = new Position(7, 7);
        Position pos6 = new Position(8, 7);
        Position pos7 = new Position(7, 8);
        Position pos8 = new Position(8, 8);

        Mountain mountain2 = new Mountain();
        Sea sea2 = new Sea();
        Sea sea3 = new Sea();
        Sea sea4 = new Sea();

        board.putTile(pos5, mountain2);
        board.putTile(pos6, sea2);
        board.putTile(pos7, sea3);
        board.putTile(pos8, sea4);

        // Add assertions for each condition
        assertTrue(port.canBuildPortOnIsland(board, player), "canBuildPortOnIsland failed");
        assertTrue(port.canBuildPortWithResources(player), "canBuildPortWithResources failed");
        assertTrue(port.isAquaticTileNextTo(board, pos5), "isAquaticTileNextTo failed");
        assertTrue(port.canBuildAt(board, pos5), "canBuildAt failed");

        assertTrue(port.canBuild(board, player, pos5));
        assertFalse(port.canBuild(board, player, pos6));
    }
}
