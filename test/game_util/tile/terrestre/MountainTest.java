package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Mountain;

public class MountainTest {
    /**
     * Tests if a Mountain tile is displayed correctly.
     * Ensures displayTile() returns "Mountain".
     */
    @Test void displayTileTest() {
        Mountain mountain = new Mountain();
        assertEquals("Mountain", mountain.displayTile());
    }

      /**
     * Tests if a Mountain instance is initialized correctly.
     * Verifies default name, resource, owner, and building values.
     */
    @Test void testMountainConstructor(){
        Mountain mountain = new Mountain();
        assertEquals("Mountain",mountain.getName());
        assertEquals("Ore", mountain.getResource());
        assertEquals(null, mountain.getOwner());
        assertEquals(null, mountain.getBuilding());
    }

}
