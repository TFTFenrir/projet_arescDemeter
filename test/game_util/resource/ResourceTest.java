package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ResourceTest {

    private Resource fish;
    private Resource beef;
    private Resource beef2;

    @BeforeEach
    public void before(){
        fish = new Resource("Fish");
        beef = new Resource("Beef");
        beef2 = new Resource("Beef");
    }
    
    @Test
    public void testConstructor(){
        assertEquals("Fish", fish.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Beef", beef.getName());
        assertNotEquals("Beef", fish.getName());
    }

    @Test
    public void testEquals(){
        assertTrue(beef2.equals(beef));
        assertFalse(beef.equals(fish));
    }

}
