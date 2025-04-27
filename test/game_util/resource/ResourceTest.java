package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ResourceTest {

    private Resource fish;
    private Resource beef;
    private Ore ore;
    private Wheat wheat;
    private Resource beef2;

    @BeforeEach
    public void before(){
        wheat = new Wheat();
        beef = new Resource("Beef");
        ore = new Ore();
        beef2 = new Resource("Beef2");
    }
    
    @Test
    public void testConstructor(){
        assertEquals("Beef", beef.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Beef", beef.getName());
        assertNotEquals("Beef", ore.getName());
    }

    @Test
    public void testEquals(){
        assertTrue(beef2.equals(beef));
        assertFalse(ore.equals(wheat));
    }

}
