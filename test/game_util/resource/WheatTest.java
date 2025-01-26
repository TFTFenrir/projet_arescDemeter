package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class WheatTest {
    
    @Test
    public void testOreConstructor(){
        Resource wheat = new Wheat();
        assertEquals("Wheat", wheat.getName());
    }

}