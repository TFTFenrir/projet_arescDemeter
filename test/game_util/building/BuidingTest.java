package game_util.building;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

public class BuidingTest {

    @BeforeEach
    public before(){
        Building building = new Building(1,1,"building");
    }

    @Test
    public void testConstructor(){
        assertEquals(1, building.getSize());
        assertEquals(1, building.getMultiplicatorResource());
        assertEquals("building", building.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("building", building.getName());
    }

    @Test
    public void testGetSize(){
        assertEquals(1, building.getSize());
    }

    @Test
    public void testGetMultiplicatorResource(){
        assertEquals(1, building.getMultiplicatorResource());
    }

    

}
