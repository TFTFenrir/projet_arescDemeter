package game_util.tile;
import game_util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TileTest {

    //getResource test
    @Test void testGetResource() {
        Tile tile = new Tile();
        Resource resource = new Resource();
        tile.resource = resource;
        assertEquals(resource, tile.getResource());
    }

    //getOwner test
    @Test void testGetOwner() {
        Tile tile = new Tile();
        Player owner = new Player();
        tile.owner = owner;
        assertEquals(owner, tile.getOwner());
    }

    //getBuilding test
    @Test void testGetBuilding() {
        Tile tile = new Tile();
        Building building = new Building();
        tile.building = building;
        assertEquals(building, tile.getBuilding());
    }

    //setOwner test
    @Test void testSetOwner() {
        Tile tile = new Tile();
        Player owner = new Player();
        tile.setOwner(owner);
        assertEquals(owner, tile.owner);
    }

    //putBuilding test
    @Test void putBuilding() {
        Tile tile = new Tile();
        Building building = new Building();
        tile.putBuilding(building);
        assertEquals(building, tile.building);
    }

    // Constructor test
    @Test void testConstructor() {
        Resource resource = new Resource();
        Player owner = new Player();
        Building building = new Building();
        Tile tile = new Tile(resource, owner, building);
        assertEquals(resource, tile.resource);
        assertEquals(owner, tile.owner);
        assertEquals(building, tile.building);
    }

    // Default constructor
    @Test void testConstructorDefault() {
        Tile tile = new Tile();
        assertNull(tile.resource);
        assertNull(tile.owner);
        assertNull(tile.building);
    }
}
