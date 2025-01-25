package game_util.tile;

import game_util.*;
import game_util.resource.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TileTest {

    @Test
    public void testConstructor(){
        Resource Ore = new Ore();
        Tile tile = new Tile(Ore);
        assertEquals(Ore, tile.getResource());
        assertEquals(null, tile.getOwner());
        assertEquals(null, tile.getBuilding());
    }

    @Test
    public void testGetResource() {
        Resource wood = new Wood();
        Tile tile = new Tile(wood);
        assertEquals(wood, tile.getResource());
    }

    @Test void testGetOwner() {
        Resource Ore = new Ore();
        Tile tile = new Tile(Ore);
        assertEquals(null, tile.getOwner());
        Player owner = new Player("Player1");
        tile.setOwner(owner);
        assertEquals(owner, tile.getOwner());
    }

    @Test 
    public void testGetBuilding() {
        Resource Ore = new Ore();
        Tile tile = new Tile(Ore);
        assertEquals(null, tile.getBuilding());
        Building building = new Building("Castle");
        tile.putBuilding(building);
        assertEquals(building, tile.getBuilding());
    }

    @Test 
    public void testSetOwner() {
        Resource wheat = new Wheat();
        Tile tile = new Tile(wheat);
        assertEquals(null, tile.getOwner());
        Player owner = new Player("Player1");
        tile.setOwner(owner);
        assertEquals(owner, tile.getOwner());
    }

    //putBuilding test
    @Test 
    public void putBuilding() {
        Resource wheat = new Wheat();
        Tile tile = new Tile(wheat);
        assertEquals(null, tile.getBuilding());
        Building building = new Building("Castle");
        tile.putBuilding(building);
        assertEquals(building, tile.getBuilding());
    }

}
