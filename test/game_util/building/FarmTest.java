package game_util.building;
import org.junit.jupiter.api.*;

import game_util.Player;
import game_util.resource.*;
import game_util.tile.Tile;
import game_util.tile.terrestre.Pasture;
import game_util.tile.terrestre.Terrestrial;

import static org.junit.jupiter.api.Assertions.*;

public class FarmTest {
    
    @Test 
    public void testConstructor() {
        Farm farm = new Farm();
        assertEquals("Farm", farm.getName());
        assertEquals(1, farm.getSize());
        assertEquals(1, farm.getMultiplicatorResource());
    }

    @Test 
    public void testEvolve() {
        Farm farm = new Farm();
        farm.evolveToExploitation();
        assertEquals(2, farm.getSize());
        assertEquals(2, farm.getMultiplicatorResource());
    }

    @Test 
    public void testDisplayBuilding() {
        Farm farm = new Farm();
        Tile tile = new Pasture();
        tile.setBuilding(farm);
        tile.displayBuilding();
        assertEquals("Fa", farm.getName().substring(0, 2));
    }

    @Test 
    public void testGetName() {
        Farm farm = new Farm();
        assertEquals(farm.getName(), "Farm");
    }

    @Test 
    public void testGetSize() {
        Farm farm = new Farm();
        assertEquals(farm.getSize(), 1);
    }

    @Test 
    public void testGetMultiplicatorResource() {
        Farm farm = new Farm();
        assertEquals(farm.getMultiplicatorResource(), 1);
    }

    @Test 
        public void testCanBuildFarm() {
        Farm farm = new Farm();
        Player player = new Player("player");
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        assertTrue(farm.canBuild(player));
    }

}
