package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import game_util.*;
import game_util.resource.*;

public class CampTest {

    private Camp camp;
    private Player player;

    @BeforeEach
    public void setUp() {
        camp = new Camp(1, 2, "Camp");
        player = new Player("TestPlayer");
    }

    @Test
    public void testCanBuildCampWithSufficientResources() {
        Map<Resource, Integer> resources = new HashMap<>();
        resources.put(new Wood(), 2);
        resources.put(new Ore(), 3);
        player.getAllResources();

        assertTrue(camp.canBuildCamp(player));
    }

    @Test
    public void testCanBuildCampWithInsufficientResources() {
        Map<Resource, Integer> resources = new HashMap<>();
        resources.put(new Wood(), 1);
        resources.put(new Ore(), 3);
        player.getAllResources();

        assertFalse(camp.canBuildCamp(player));
    }

    @Test
    public void testCanBuildCampWithNoResources() {
        Map<Resource, Integer> resources = new HashMap<>();
        player.getAllResources();

        assertFalse(camp.canBuildCamp(player));
    }

    @Test
    public void testInitialNbWarrior() {
        assertEquals(1, camp.getNbWarrior());
    }
}
