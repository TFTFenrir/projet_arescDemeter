package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Pasture;

public class PastureTest {
    @Test void displayTileTest() {
        Pasture pasture = new Pasture();
        assertEquals("Pasture", pasture.displayTile());
    }
}
