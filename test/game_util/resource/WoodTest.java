package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class WoodTest {
    
    @Test
    public void testWoodConstructor(){
        Resource wood = new Wood();
        assertEquals("Wood", wood.getName());
    }

}