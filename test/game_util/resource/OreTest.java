package game_util.resource;

import javax.crypto.spec.OAEPParameterSpec;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class OreTest {

    private Ore ore;
    private Ore ore2;
    private  Resource fish;

    @BeforeEach
    public void before(){
        ore = new Ore();
        ore2 = new Ore();
        fish = new Resource("Fish");
    }
    
    @Test
    public void testOreConstructor(){
        assertEquals("Ore", ore.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Ore", ore.getName());
    }

    @Test
    public void testEquals(){
        assertFalse(fish.equals(ore));
        assertTrue(ore2.equals(ore));
    }



}