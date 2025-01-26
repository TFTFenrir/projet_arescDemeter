package game_util.tile.aquatique;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import game_util.resource.*;
import game_util.tile.*;

public class AquatiqueTest {

    /**
     * Tests if a Aquatique instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testAquatiqueConstructor(){
        Resource resource = new Resource("resource");
        Tile Aquatique = new Aquatique(resource,"Aquatique");
        assertEquals("Aquatique",Aquatique.getName());
        assertEquals(resource, Aquatique.getResource());
        assertEquals(null, Aquatique.getOwner());
        assertEquals(null, Aquatique.getBuilding());
    }

     /**
     * Tests if a Aquatique tile is displayed correctly.
     * Ensures displayTile() returns "Aq".
     */
    @Test 
    public void testdisplayTile() {
        Resource resource = new Resource("resource");
        Tile Aquatique = new Aquatique(resource,"Aquatique");
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Aquatique.displayTile();
        assertEquals("Aq", outContent.toString().trim());
    }

}
