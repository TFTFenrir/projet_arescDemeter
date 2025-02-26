package game_util.building;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Test;
import game_util.*;
import game_util.resource.*;
import game_util.tile.Tile;
import game_util.tile.terrestre.*;
import game_util.building.*;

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
