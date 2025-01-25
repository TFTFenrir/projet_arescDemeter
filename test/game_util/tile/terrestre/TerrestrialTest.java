package game_util.tile.terrestre;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import game_util.tile.terrestre.Terrestrial;

public class TerrestrialTest {
    @Test void displayTileTest() {
        Terrestrial terrestrial = new Terrestrial();
        assertEquals("Terrestrial", terrestrial.displayTile());
    }
}
