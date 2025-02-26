package game_util.building;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.Tile;
import game_util.tile.*;
import game_util.building.*;

public class BuildingTest {

    @Test
    public void testConstructor(){
        Building building = new Farm();
        assertEquals(1, building.getSize());
        assertEquals(1, building.getMultiplicatorResource());
        assertEquals("Farm", building.getName());
    }

    @Test
    public void testGetName(){
        Building building = new Farm();
        assertEquals("Farm", building.getName());
    }

    @Test
    public void testGetSize(){
        Building building = new Farm();
        assertEquals(1, building.getSize());
    }

    @Test
    public void testGetMultiplicatorResource(){
        Building building = new Farm();
        assertEquals(1, building.getMultiplicatorResource());
    }

    @Test
    public void testDisplayBuilding(){

    }
}
