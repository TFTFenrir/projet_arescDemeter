package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Field;

public class FieldTest {

    /**
     * Tests if the displayTile() method correctly returns the name of the tile.
     * Ensures the method returns "Field" for a Field instance.
     */
    @Test void displayTileTest() {
        Field field = new Field();
        assertEquals("Field", field.displayTile());
    }

    /**
     * Tests if a Field instance is initialized correctly.
     * Verifies default name, resource, owner, and building values.
     */
    @Test
    void testFieldConstructor() {
        Field field = new Field();
        assertEquals("Field", field.getName());
        assertEquals("Wheat", field.getResource());
        assertEquals(null, field.getOwner());
        assertEquals(null, field.getBuilding());
}
