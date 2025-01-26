package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class ResourceTest {
    
    @Test
    public void testConstructor(){
        Resource fish = new Resource("Fish");
        assertEquals("Fish", fish.getName());
    }

    @Test
    public void testGetName(){
        Resource fish = new Resource("Fish");
        Resource beef = new Resource("Beef");
        assertEquals("Beef", beef.getName());
        assertNotEquals("Beef", fish.getName());
    }

    @Test
    public void testEquals(){
        Resource fish = new Resource("Fish");
        Resource beef = new Resource("Beef");
        Resource beef2 = new Resource("Beef");
        assertTrue(beef2.equals(beef));
        assertFalse(beef.equals(fish));
    }

    @Test
    public void testToString(){
        Resource fish = new Resource("Fish");
        assertEquals("La ressource est Fish.", fish.toString());
    }

}
