package game_util.tile.terrestre;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import game_util.resource.*;
import game_util.tile.*;

public class PastureTest {

    @Test
    public void testPastureConstructor(){
        Pasture pasture = new Pasture();
        assertEquals("Pasture",pasture.getName());
        assertEquals("Sheep", pasture.getResource());
        assertEquals(null, pasture.getOwner());
        assertEquals(null, pasture.getBuilding());
    }
    
    @Test 
    public void testdisplayTile() {
        Resource resource = new Resource("resource");
        Tile Pasture = new Pasture(resource,"terristrial");
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Pasture.displayTile();
        assertEquals("te", outContent.toString().trim());
    }

}
