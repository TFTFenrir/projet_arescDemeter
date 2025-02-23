package game_util.tile;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.Terrestrial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import game_util.building.*;

public class TileTest {

    @Test
    public void testConstructor(){
        Resource Ore = new Ore();
        Tile tile = new Terrestrial(Ore,"Mountain");
        assertEquals(Ore, tile.getResource());
        assertEquals("Mountain", tile.getName());
        assertEquals(null, tile.getOwner());
        assertEquals(null, tile.getBuilding());
    }

    @Test
    public void testGetResource() {
        Resource wood = new Wood();
        Tile tile = new Terrestrial(wood,"Forest");
        assertEquals(wood, tile.getResource());
    }

    @Test
    public void testGetName() {
        Resource wood = new Wood();
        Tile tile = new Terrestrial(wood,"Forest");
        assertEquals("Forest", tile.getName());
    }

    @Test 
    public void testGetOwner() {
        Resource Ore = new Ore();
        Tile tile = new Terrestrial(Ore,"Mountain");
        assertEquals(null, tile.getOwner());
        Player owner = new Player("Player1");
        tile.setOwner(owner);
        assertEquals(owner, tile.getOwner());
    }

    @Test 
    public void testGetBuilding() {
        Resource Ore = new Ore();
        Tile tile = new Terrestrial(Ore,"Mountain");
        assertEquals(null, tile.getBuilding());
        Building building = new Army();
        tile.setBuilding(building);
        assertEquals(building, tile.getBuilding());
    }

    @Test 
    public void testSetOwner() {
        Resource wheat = new Wheat();
        Tile tile = new Terrestrial(wheat,"Pasturage");
        assertEquals(null, tile.getOwner());
        Player owner = new Player("Player1");
        tile.setOwner(owner);
        assertEquals(owner, tile.getOwner());
    }

    @Test 
    public void testputBuilding() {
        Resource wheat = new Wheat();
        Tile tile = new Terrestrial(wheat,"Pasturage");
        assertEquals(null, tile.getBuilding());
        Building building = new Army();
        tile.setBuilding(building);
        assertEquals(building, tile.getBuilding());
    }

    @Test
    public void testDisplayTile() {
        Resource resource = new Resource("Gold");
        Tile tile = new Terrestrial(resource, "GoldMine");
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        tile.displayTile();
        assertEquals("Go", outContent.toString().trim());
    }

}
