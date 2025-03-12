package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.Test;
import game_util.resource.*;
import game_util.Player;
import game_util.Board;
import game_util.Position;
import game_util.tile.terrestre.*;


public class PortTest {
    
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
    public void canBuildPortWithResources() {
        Port port = new Port();
        Player player = new Player("player");
        player.addResource(new Wood(), 1);
        player.addResource(new Sheep(),2);
        assertTrue(port.canBuildPortWithResources(player));
    }

    @Test
    public void canBuildAt(){
        Port port = new Port();
        Board board = new Board(10, 10);
        Position pos = new Position(0, 0);
        assertTrue(port.canBuildAt(board, pos));
    }

    @Test 
    public void canBuild(){
        Port port = new Port();
        Player player = new Player("player");
        player.addResource(new Wood(), 1);
        player.addResource(new Sheep(),2);
        assertTrue(port.canBuild(player));
    }

    @Test 
    public void canBuildPort() {
        Port port = new Port();
        Player player = new Player("player");
        player.addResource(new Wood(), 1);
        player.addResource(new Sheep(),2);
        assertTrue(port.canBuildPort(player));
    }

    @Test 
    public void isAquaticTileNextTo(){
        Board board = new Board(10, 10);
        Position pos = new Position(0, 0);
        Port port = new Port(pos);
        board.setTile(new Position(0, 1), new Aquatic());
        assertTrue(port.isAquaticTileNextTo(board, pos));
    }

    @Test 
    public void isAquaticTileNextToFalse(){
        Port port = new Port();
        Board board = new Board(10, 10);
        Position pos = new Position(0, 0);
        assertFalse(port.isAquaticTileNextTo(board, pos));
    }

    @Test 
    public void hasTwoBuildingsOnSameIsland(){
        Port port = new Port();
        Board board = new Board(3);
        Player player = new Player("player");
        board.getTile(new Position(0, 0)).setBuilding(new Building(player));
        board.getTile(new Position(0, 1)).setBuilding(new Building(player));
        assertTrue(port.hasTwoBuildingsOnSameIsland(board, player));
    }

    @Test 
    public void hasTwoBuildingsOnEveryIslands() {
        Port port = new Port();
        Board board = new Board(3);
        Player player = new Player("player");
        board.getTile(new Position(0, 0)).setBuilding(new Building(player));
        board.getTile(new Position(0, 1)).setBuilding(new Building(player));
        assertTrue(port.hasTwoBuildingsOnEveryIslands(board, player));
    }

    @Test 
    public void testHasPort() {
        Port port = new Port();
        Board board = new Board(3);
        Player player = new Player("player");
        board.getTile(new Position(0, 0)).setBuilding(new Building(player));
        board.getTile(new Position(0, 1)).setBuilding(new Building(player));
        assertTrue(port.hasPort(board, player));
    }
}
