package game_util;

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
    }

    @Test
    public void testGetName(){
        Player player1 = new Player("Player1");
        assertEquals("Player1", player1.getName());
    }

    @Test
    public void testGetAllResources(){
        Player player1 = new Player("Player1");
        assertEquals(0, player1.getAllResources().size());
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
    public void testToString(){
        Player player1 = new Player("Player1");
        assertEquals("Le joueur Player1 possède 0 ressources.", player1.toString());
    }

    @Test
    public void testAddResource(){
        Player player1 = new Player("Player1");
        Resource resource = new Resource("Silver");
        player1.addResource(resource, 1);
        assertEquals(1, player1.getAllResources().size());
        assertEquals(1, player1.getAllResources().get(resource));
    }
    
    @Test
    public void testRemoveResource(){
        Player player1 = new Player("Player1");
        Resource resource = new Resource("Silver");
        player1.addResource(resource, 1);
        assertEquals(1, player1.getAllResources().size());
        assertEquals(1, player1.getAllResources().get(resource));
        player1.removeResource(resource, 1);
        assertEquals(0, player1.getAllResources().size());
    }

}
