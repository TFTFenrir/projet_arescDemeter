package game_util.building;

import org.junit.jupiter.api.BeforeEach;
import game_util.Player;
import game_util.resource.*;
import game_util.tile.Tile;
import game_util.tile.aquatique.Aquatique;
import game_util.tile.terrestre.Pasture;
import game_util.tile.terrestre.Terrestrial;

import static org.junit.jupiter.api.Assertions.*;

public class PortTest {
    
    @Test 
    public void testConstructor (){
        Port port = new Port();
        assertEquals("Port", port.getName());
        assertEquals(1, port.getSize());
        assertEquals(1, port.getMultiplicatorResource());
    }

    @Test 
    public void testGetName(){
        Port port = new Port();
        assertEquals("Port", port.getName());
    }

    @Test 
    public void testGetSize(){
        Port port = new Port();
        assertEquals(1, port.getSize());
    }

    @Test 
    public void testGetMultiplicatorResource(){
        Port port = new Port();
        assertEquals(1, port.getMultiplicatorResource());
    }

}
