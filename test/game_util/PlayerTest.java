package game_util;

import game_util.resource.*;
import game_util.*;
import game_util.building.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game_util.resource.Resource;
import game_util.resource.Wood;

public class PlayerTest {

    @Test
    public void testConstructor(){
        Player player1 = new Player("Player1");
        assertEquals("Player1", player1.getName());
        assertEquals(0, player1.getAllResources().size());
        assertEquals(0, player1.getAllBuildings().size());
    }

    @Test
    public void testGetName(){
        Player player1 = new Player("Player1");
        assertEquals("Player1", player1.getName());
    }

    @Test
    public void testGetAllResources(){
        Player player1 = new Player("Player1");
        assertTrue(player1.getAllResources().isEmpty());
    }

    @Test void testGetAllBuildings(){
        Player player1 = new Player("Player1");
        assertTrue(player1.getAllBuildings().isEmpty());
    }

    @Test
    public void testCountOfResource(){
        Player player1 = new Player("Player1");
        Resource resource = new Resource("Silver");
        assertEquals(0, player1.countOfResource());
        player1.getAllResources().put(resource,1);
        assertEquals(1, player1.countOfResource());
    }

    @Test
    public void testCountOfBuilding(){
        Player player1 = new Player("Player1");
        Building building = new Farm();
        assertEquals(0, player1.countOfBuilding());
        player1.getAllBuildings().put(building,1);
        assertEquals(1, player1.countOfBuilding());
    }

    @Test
    public void testToString(){
        Player player1 = new Player("Player1");
        assertEquals("Le joueur Player1 possède 0 ressources et 0 buildings.", player1.toString());
    }

    @Test
    public void testAddResource(){
        Player player1 = new Player("Player1");
        Resource resource = new Resource("Silver");
        player1.addResource(resource, 1);
        assertEquals(true, player1.getAllResources().containsKey(resource));
        assertEquals(1, player1.getAllResources().get(resource));
    }
    
    @Test
    public void testRemoveResource(){
        Player player1 = new Player("Player1");
        Resource resource = new Resource("Silver");
        player1.addResource(resource, 1);
        assertEquals(true, player1.getAllResources().containsKey(resource));
        assertEquals(1, player1.getAllResources().get(resource));
        player1.removeResource(resource, 1);
        assertEquals(false, player1.getAllResources().containsKey(resource));
        assertEquals(null, player1.getAllResources().get(resource));    
    }

    @Test
    public void testAddBuilding(){
        Player player1 = new Player("Player1");
        Building building = new Farm();
        player1.addBuilding(building, 1);
        assertEquals(true, player1.getAllBuildings().containsKey(building));
        assertEquals(1, player1.getAllBuildings().get(building));
    }

    @Test
    public void testRemoveBuilding(){
        Player player1 = new Player("Player1");
        Building building = new Farm();
        player1.addBuilding(building, 1);
        assertEquals(true, player1.getAllBuildings().containsKey(building));
        assertEquals(1, player1.getAllBuildings().get(building));
        player1.removeBuilding(building, 1);
        assertEquals(false, player1.getAllBuildings().containsKey(building));
        assertEquals(null, player1.getAllBuildings().get(building));    
    }
}
