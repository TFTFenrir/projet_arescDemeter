package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class OreTest {
    
    @Test
    public void testOreConstructor(){
        Resource ore = new Ore();
        assertEquals("Ore", ore.getName());
    }

}