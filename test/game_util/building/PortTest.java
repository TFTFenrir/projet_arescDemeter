package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import game_util.resource.*;
import game_util.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;
import java.io.ByteArrayInputStream;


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
        board = new Board(10,10);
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
        assertEquals("Port", port.getName());
        assertEquals(1, port.getSize());
        assertEquals(1, port.getMultiplicatorResource());
    }

    @Test 
    public void testGetName(){
        assertEquals("Port", port.getName());
    }

    @Test 
    public void testGetSize(){
        assertEquals(1, port.getSize());
    }

    @Test 
    public void testGetMultiplicatorResource(){
        assertEquals(1, port.getMultiplicatorResource());
    }

    @Test 
    public void hasTwoBuildingsOnSameIsland(){
        Port port = new Port();
        Board board = new Board(10,10);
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
        assertTrue(port.hasPort(player));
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
        assertFalse(port.hasPort(player));
    }

    @Test
    public void canBuildPortOnIsland(){
        player.addResource(wood, 1);
        assertFalse(port.canBuild(player));
    }

    @Test 
    public void canBuildPortWithResources() {
        player.addResource(sheep,2);
        assertFalse(port.canBuild(player));
        player.addResource(wood, 1);
        assertTrue(port.canBuild(player));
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
        Position pos2 = new Position(1, 0);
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
        assertTrue(port.canBuildPortOnIsland(board, player, pos1), "canBuildPortOnIsland failed");
        assertTrue(port.canBuild(player), "canBuildPortWithResources failed");
        assertTrue(port.isAquaticTileNextTo(board, pos3), "isAquaticTileNextTo failed");
        assertTrue(port.canBuildAt(board, pos3), "canBuildAt failed");

        assertTrue(port.canBuild(player) && port.canBuildAt(board, pos3));
        assertFalse(port.canBuild(player) && port.canBuildAt(board, pos4));
    }

    @Test 
    public void canBuildPortOnAnotherIsland() {
        
        /**
         * Initialize the first island where we can build a port
         */
        Position pos2 = new Position(1, 0);
        Position pos3 = new Position(0, 1);
        Position pos4 = new Position(1, 1);

        player.addResource(wood, 100);
        player.addResource((sheep), 200);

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
        assertTrue(port.canBuildPortOnIsland(board, player, pos1), "canBuildPortOnIsland failed");
        assertTrue(port.canBuild(player), "canBuildPortWithResources failed");
        assertTrue(port.isAquaticTileNextTo(board, pos3), "isAquaticTileNextTo failed");
        assertTrue(port.canBuildAt(board, pos3), "canBuildAt failed");

        assertTrue(port.canBuild(player) && port.canBuildAt(board, pos3));
        assertFalse(port.canBuild(player) && port.canBuildAt(board, pos4));


        /**
         * Initialize the second island where we can build a port
         */

        Position pos5 = new Position(7, 7);
        Position pos6 = new Position(8, 7);
        Position pos7 = new Position(7, 8);
        Position pos8 = new Position(8, 8);

        Mountain mountain2 = new Mountain();

        board.putTile(pos5, mountain2);
        board.putTile(pos6, sea);
        board.putTile(pos7, sea);
        board.putTile(pos8, sea);

        // Add assertions for each condition
        assertTrue(port.canBuildPortOnIsland(board, player, pos5), "canBuildPortOnIsland failed");
        assertTrue(port.canBuild(player), "canBuildPortWithResources failed");
        assertTrue(port.isAquaticTileNextTo(board, pos5), "isAquaticTileNextTo failed");
        assertTrue(port.canBuildAt(board, pos5), "canBuildAt failed");

        assertTrue(port.canBuild(player) && port.canBuildAt(board, pos5));
        assertFalse(port.canBuild(player) && port.canBuildAt(board, pos6));
    }

    @Test
    public void testCanBuildPortOnIsland() {
        // Initialisation de l'île
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(0, 1);
        Position pos3 = new Position(1, 0);
        Position pos4 = new Position(1, 1);

        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.putTile(pos3, pasture);
        board.putTile(pos4, sea);

        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);

        // Ajout des ressources nécessaires
        player.addResource(wood, 1);
        player.addResource(sheep, 2);

        // Vérifie que le port peut être construit sur l'île
        assertTrue(port.canBuildPortOnIsland(board, player, pos1));
    }

    @Test
    public void testAskPositionValidForPort() {
        String input = "3 3\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Replace System.in with our input stream

        Position result = Position.askPosition(); // Assuming Position.askPosition() reads and returns a Position object

        player.addResource(new Wood(), 2); // Add necessary resources
        player.addResource(new Sheep(), 3); // Add necessary resources

        board.putTile(new Position(3, 3), new Forest());
        board.putTile(new Position(3, 4), new Sea()); // Ensure aquatic tile is nearby

        assertEquals(new Position(3, 3), result);
        assertTrue(port.canBuildAt(board, result));
        assertTrue(port.isAquaticTileNextTo(board, result));
        assertTrue(port.canBuild(player));
    }

    @Test
    public void testAskPositionInvalidForPort() {
        String input = "4 4\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Replace System.in with our input stream

        Position result = Position.askPosition(); // Assuming Position.askPosition() reads and returns a Position object

        player.addResource(new Wood(), 1); // Add insufficient resources
        player.addResource(new Sheep(), 1); // Add insufficient resources

        board.putTile(new Position(4, 4), new Mountain());
        board.putTile(new Position(4, 5), new Forest()); // No aquatic tile nearby

        assertEquals(new Position(4, 4), result);
        assertFalse(port.canBuildAt(board, result));
        assertFalse(port.isAquaticTileNextTo(board, result));
        assertFalse(port.canBuild(player));
    }

    @Test
    public void testAskPositionValidWithAquaticTile() {
        String input = "5 5\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Replace System.in with our input stream

        Position result = Position.askPosition(); // Assuming Position.askPosition() reads and returns a Position object

        player.addResource(new Wood(), 2); // Add necessary resources
        player.addResource(new Sheep(), 2); // Add necessary resources

        board.putTile(new Position(5, 5), new Pasture());
        board.putTile(new Position(5, 6), new Sea()); // Ensure aquatic tile is nearby

        assertEquals(new Position(5, 5), result);
        assertTrue(port.canBuildAt(board, result));
        assertTrue(port.isAquaticTileNextTo(board, result));
        assertTrue(port.canBuild(player));
    }

    @Test
    public void testAskPositionInvalidWithoutResources() {
        String input = "6 6\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Replace System.in with our input stream

        Position result = Position.askPosition(); // Assuming Position.askPosition() reads and returns a Position object

        board.putTile(new Position(6, 6), new Forest());
        board.putTile(new Position(6, 7), new Sea()); // Ensure aquatic tile is nearby

        assertEquals(new Position(6, 6), result);
        assertTrue(port.canBuildAt(board, result));
        assertTrue(port.isAquaticTileNextTo(board, result));
        assertFalse(port.canBuild(player)); // Player lacks resources
    }
}
