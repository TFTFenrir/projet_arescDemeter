package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Field;

public class FieldTest {
    
    @Test void displayTileTest() {
        Field field = new Field();
        assertEquals("Field", field.displayTile());
    }
}
