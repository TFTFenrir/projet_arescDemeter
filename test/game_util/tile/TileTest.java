package game_util.tile;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.Terrestrial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import game_util.building.*;

public class TileTest {

    private Ore ore;
    private Tile tile;
    private Player owner;
    private Building building;

    @BeforeEach
    public void before() {
        ore = new Ore();
        tile = new Terrestrial(ore, "Mountain");
        owner = new Player("Player1");
        building = new Army();
    }

    @Test
    public void testConstructor(){
        assertEquals(ore, tile.getResource());
        assertEquals("Mountain", tile.getName());
        assertEquals(null, tile.getOwner());
        assertEquals(null, tile.getBuilding());
    }

    @Test
    public void testGetResource() {
        assertEquals(ore, tile.getResource());
    }

    @Test
    public void testGetName() {
        assertEquals("Mountain", tile.getName());
    }

    @Test 
    public void testGetOwner() {
        assertEquals(null, tile.getOwner());
        tile.setOwner(owner);
        assertEquals(owner, tile.getOwner());
    }

    @Test 
    public void testGetBuilding() {
        assertEquals(null, tile.getBuilding());
        tile.setBuilding(building);
        assertEquals(building, tile.getBuilding());
    }

    @Test 
    public void testSetOwner() {
        assertEquals(null, tile.getOwner());
        tile.setOwner(owner);
        assertEquals(owner, tile.getOwner());
    }

    @Test
    public void testSetBuilding() {
        assertEquals(null, tile.getBuilding());
        tile.setBuilding(building);
        assertEquals(building, tile.getBuilding());
    }

    @Test
    public void testDisplayTile() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        tile.displayTile();
        assertEquals("Mo", outContent.toString().trim());
    }

    @Test
    public void testDisplayBuildingWithoutBuilding() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        tile.displayBuilding();
        assertEquals("--", outContent.toString().trim());
    }

    @Test
    public void testDisplayBuildingWithBuilding() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        tile.setBuilding(building);
        tile.displayBuilding();
        assertEquals("Ar", outContent.toString().trim());
    }

    @Test
    public void testDisplayOwnerWithoutOwner() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        tile.displayOwner();
        assertEquals("..", outContent.toString().trim());
    }

    @Test
    public void testDisplayOwnerWithOwner() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        tile.setOwner(owner);
        tile.displayOwner();
        assertEquals("Pl", outContent.toString().trim());
    }

    @Test
    public void testSetOwnerWithNull() {
        tile.setOwner(null);
        assertEquals(null, tile.getOwner());
    }

    @Test
    public void testSetBuildingWithNull() {
        tile.setBuilding(null);
        assertEquals(null, tile.getBuilding());
    }

    @Test
    public void testDisplayTileWithShortName() {
        Tile shortNameTile = new Terrestrial(ore, "A");
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        shortNameTile.displayTile();
        assertEquals("A", outContent.toString().trim());
    }

    @Test
    public void testDisplayTileWithEmptyName() {
        Tile emptyNameTile = new Terrestrial(ore, "");
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        emptyNameTile.displayTile();
        assertEquals("", outContent.toString().trim());
    }

    @Test
    public void testHarvestMethod() {
        assertThrows(UnsupportedOperationException.class, () -> {
            tile.harvest();
        });
    }


}
