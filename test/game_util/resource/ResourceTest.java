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
        fish = new Resource("Fish");
        beef = new Resource("Beef");
        ore = new Ore();
        wheat = new Wheat();
        beef2 = new Resource("Beef");
    }
    
    @Test
    public void testConstructor(){
        assertEquals("Fish", fish.getName());
        assertEquals("Beef", beef.getName());
        assertEquals("Ore", ore.getName());
        assertEquals("Wheat", wheat.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Fish", fish.getName());
        assertEquals("Beef", beef.getName());
        assertEquals("Ore", ore.getName());
        assertEquals("Wheat", wheat.getName());
    }

    @Test
    public void testEquals(){
        assertTrue(fish.equals(fish));
        assertFalse(fish.equals(beef));
        assertFalse(fish.equals(null));
        assertFalse(fish.equals(new Object()));
        assertTrue(beef.equals(beef2));
    }

    @Test
    public void testHashCode(){
        assertEquals(fish.hashCode(), fish.hashCode());
        assertNotEquals(fish.hashCode(), beef.hashCode());
        assertNotEquals(fish.hashCode(), new Object().hashCode());
        assertEquals(beef.hashCode(), beef2.hashCode());
    }

}
