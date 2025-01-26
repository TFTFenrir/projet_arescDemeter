package game_util.tile.terrestre;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import game_util.resource.*;
import game_util.tile.*;

public class TerrestrialTest {

    @Test
    public void testTerristrialConstructor(){
        Resource resource = new Resource("resource");
        Tile terrestrial = new Terrestrial(resource,"terristrial");
        assertEquals("terristrial",terrestrial.getName());
        assertEquals(resource, terrestrial.getResource());
        assertEquals(null, terrestrial.getOwner());
        assertEquals(null, terrestrial.getBuilding());
    }
    
    @Test 
    public void testdisplayTile() {
        Resource resource = new Resource("resource");
        Tile terrestrial = new Terrestrial(resource,"Terristrial");
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        terrestrial.displayTile();
        assertEquals("Te", outContent.toString().trim());
    }

}
