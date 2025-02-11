package game_util.building;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class BuildingTest {

    private Building building;

    @BeforeEach
    public void setUp(){
        Building building = new Farm();
    }

    @Test
    public void testConstructor(){
        assertEquals(1, building.getSize());aylist.java:1597)
        assertEquals(1, building.getMultiplicatorResource());
        assertEquals("Farm", building.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Farm", building.getName());
    }

    @Test
    public void testGetSize(){
        assertEquals(1, building.getSize());
    }

    @Test
    public void testGetMultiplicatorResource(){
        assertEquals(1, building.getMultiplicatorResource());
    }

    @Test
    public void testDisplayBuilding(){

    }
}
