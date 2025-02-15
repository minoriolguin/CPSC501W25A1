import core.GameState;
import core.Inventory;
import core.Action;
import core.Location;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;


public class GameStateTest {
    private GameState gameState;
    private Action testAction;
    private Inventory testInventory;
    private Location testLocation;


    @BeforeEach
    void setUp() {
        gameState = new GameState();
        testLocation = new Location("Test location", "A test location.", new HashMap<>(), new HashMap<>());
        testInventory = new Inventory();
        Set<Location> locations = new HashSet<>();
        locations.add(testLocation);
        testAction = new Action(locations, testLocation, new HashMap<>(), new HashMap<>(), testInventory);

        gameState.initializeWorld();
    }

    @Test
    void testInitialGameState() {
        assertFalse(gameState.getIsRunning());
        assertEquals(0, gameState.getStepsToComplete());
    }

    @Test
    void testSetIsRunning() {
        gameState.setIsRunning(true);
        assertTrue(gameState.getIsRunning());
    }

    @Test
    void testIncrementSteps() {
        gameState.incrementSteps();
        assertEquals(1, gameState.getStepsToComplete());
    }

    @Test
    void testSetAndGetAction() {
        gameState.initializeWorld(); // Calls initializeLocations(), setting the startingLocation
        assertNotNull(gameState.getAction());
    }

    @Test
    void testGetCurrentLocationReturnsNullInitially() {
        assertNull(gameState.getCurrentLocation());
    }

    @Test
    void testInitializeWorld() {
        gameState.initializeWorld();
        assertNotNull(gameState.getAction());
        assertNotNull(gameState.getStartingLocation());
    }

    @Test
    void testGameStateStoresLocations() {
        Set<Location> locations = new HashSet<>();
        locations.add(testLocation);
        gameState.initializeWorld();
        assertNotNull(gameState.getStartingLocation(), "Game state should have a starting location after initialization");
    }
}
