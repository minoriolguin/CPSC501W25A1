import core.Action;
import core.Character;
import core.Inventory;
import core.Item;
import core.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class ActionTest {
    Action action;
    Location startLocation;
    Location location;
    Set<Location> locationsList;
    ArrayList<String> dialogueList;
    ArrayList<String> actionList;
    Map<String, String> exitMap;
    Map<String, core.Character> characterMap;
    Map<String, Item> itemMap;
    Inventory inventory;

    @BeforeEach
    void setUp() {
        // Initialize necessary maps and their contents
        itemMap = new HashMap<>();
        exitMap = new HashMap<>();
        characterMap = new HashMap<>();
        actionList = new ArrayList<>();
        dialogueList = new ArrayList<>();

        dialogueList.add("test dialogue");
        actionList.add("take");
        Item item = new Item();
        Character character = new core.Character("testCharacter", "character for testing", dialogueList, actionList);

        itemMap.put("item1", item);
        characterMap.put("character1", character);
        exitMap.put("S", "S");
        exitMap.put("N", "N");

        // Initialize player inventory
        inventory = new Inventory();

        // Initialize test locations
        startLocation = new Location("Start", "Starting location for test", exitMap, null);
        location = new Location("Place", "A place for testing.", exitMap, null);
        locationsList = new HashSet<>();
        locationsList.add(startLocation);
        locationsList.add(location);

        action = new Action(locationsList, startLocation, characterMap, itemMap, inventory);
    }

    @Test
    public void testGetCurrentLocation() {
        assertEquals(startLocation, action.getCurrentLocation());
    }

    @Test
    public void testInitialWinFalse() {
        assertFalse(action.getWin());
    }

    @Test
    public void testPlayerWins() {
        action.playerWins();
        assertTrue(action.getWin());
    }
}
