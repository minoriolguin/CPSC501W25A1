import core.Action;
import core.Character;
import core.Inventory;
import core.Item;
import core.Location;
import org.junit.jupiter.api.AfterEach;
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
    Item testItem2;
    Item testItem;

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
        testItem = new Item();
        testItem2 = new Item();
        Character character = new core.Character("testCharacter", "character for testing", dialogueList, actionList);

        itemMap.put("item1", testItem);
        itemMap.put("item2", testItem2);
        characterMap.put("character1", character);
        exitMap.put("w", "west");
        exitMap.put("n", "Place");
        exitMap.put("e", "east");
        exitMap.put("s", "Start");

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

    @AfterEach
    void tearDown() {
        itemMap.clear();
        exitMap.clear();
        characterMap.clear();
        inventory = null;
        startLocation = null;
        location = null;
        locationsList.clear();
        actionList.clear();
        dialogueList.clear();
        dialogueList = null;
        actionList.clear();
        actionList = null;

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

    @Test
    public void testMovePlayerToValidLocation() {
        action.movePlayer("n");
        assertEquals(location, action.getCurrentLocation());
    }

    @Test
    public void testMovePlayerToInvalidLocation() {
        action.movePlayer("s");
        assertEquals(startLocation, action.getCurrentLocation()); // Should remain unchanged
    }

    @Test
    public void testUpdateLocation() {
        action.autoTransitionTo(location);
        assertEquals(location, action.getCurrentLocation());
    }

    @Test
    public void testCheckWinCondition_Success() {
        exitMap.put("n", "Riverbank");
        Location riverbankTest = new Location("Riverbank", "Location for test", exitMap, null);
        Location aboveGroundTest = new Location("Return to Above Ground", "Location for test", exitMap, null);
        locationsList.add(aboveGroundTest);
        locationsList.add(riverbankTest);
        ArrayList<String> itemAction = new ArrayList<>();
        itemAction.add("take");
        Item goldKeyTest = new Item("gold key", "gold key for test", "", itemAction);
        itemMap.put("gold key", goldKeyTest);
        inventory.addItem(goldKeyTest);
        Action testAction = new Action(locationsList, startLocation, characterMap, itemMap, inventory);

        testAction.updateLocation(aboveGroundTest.getName());
        assertEquals(aboveGroundTest, testAction.getCurrentLocation());
        testAction.checkWinCondition(riverbankTest.getName());

        assertTrue(testAction.getWin());
    }

    @Test
    public void testCheckWinCondition_Fails() {
        exitMap.put("n", "Start");
        action.autoTransitionTo(startLocation);
        assertEquals(startLocation, action.getCurrentLocation());
        action.checkWinCondition("Riverbank");
        assertFalse(action.getWin());
    }

    @Test
    public void testTakeItem_Success() {
        ArrayList<String> itemAction = new ArrayList<>();
        itemAction.add("take");
        Item goldKeyTest = new Item("gold key", "gold key for test", "", itemAction);
        itemMap.put("gold key", goldKeyTest);

        startLocation.addItem(goldKeyTest.getName());
        action.takeItem(goldKeyTest);
        assertTrue(inventory.hasItem(goldKeyTest));
        assertFalse(startLocation.hasItem("gold key"));
    }

    @Test
    public void testTakeItem_NotPresent() {
        action.takeItem(testItem);
        assertFalse(inventory.hasItem(testItem));
    }

    @Test
    public void testDropItem_Success() {
        inventory.addItem(testItem);
        action.dropItem("gold key");
        assertFalse(inventory.hasItem(testItem));
        assertFalse(startLocation.hasItem("gold key"));
    }

    @Test
    public void testDropItem_NotInInventory() {
        action.dropItem("gold key");
        assertFalse(startLocation.hasItem("gold key"));
    }

    @Test
    public void testDoorLocked_Status() {
        assertTrue(action.isDoorLocked("door1"));
        action.setDoor1Lock(false);
        assertFalse(action.isDoorLocked("door1"));
    }

    @Test
    public void testToggleLightUnlocksDoor2() {
        assertTrue(action.getDoor2Locked());
        action.toggleLight();
        assertFalse(action.getDoor2Locked());
    }

    @Test
    public void testUseKey_UnlocksDoor1() {
        ArrayList<String> itemAction = new ArrayList<>();
        itemAction.add("take");
        itemAction.add("use");
        Item goldKeyTest = new Item("gold key", "gold key for test", "", itemAction);
        itemMap.put("gold key", goldKeyTest);

        Location roomOfDoorsTest = new Location("Room Full of Doors", "Location for test", exitMap, null);
        locationsList.add(roomOfDoorsTest);
        Action testAction = new Action(locationsList, startLocation, characterMap, itemMap, inventory);

        testAction.autoTransitionTo(roomOfDoorsTest);
        testAction.getCurrentLocation().addItem(goldKeyTest.getName());
        testAction.takeItem(goldKeyTest);
        testAction.useKey(goldKeyTest.getName());
        assertFalse(testAction.getDoor1Locked());
    }

    @Test
    public void testUseKey_WithoutKey() {
        action.useKey("gold key");
        assertTrue(action.getDoor1Locked()); // Door remains locked
    }

    @Test
    public void testTalkToCharacter_Success() {
        actionList.add("talk to");
        Character testCharacter = new Character("Rabbit", "A rabbit", dialogueList, actionList);
        characterMap.put("Rabbit", testCharacter);
        startLocation.addCharacter("Rabbit");

        action.talkToCharacter("Rabbit");
        assertEquals(1, action.getCounter());
    }

    @Test
    public void testTalkToCharacter_NotInLocation() {
        actionList.add("talk to");
        Character testCharacter = new Character("Rabbit", "A rabbit", dialogueList, actionList);
        characterMap.put("Rabbit", testCharacter);

        action.talkToCharacter("Rabbit");
        assertEquals(0, action.getCounter()); // No interaction occurred
    }

    @Test
    public void testWearHat_Success() {
        ArrayList<String> actionList = new ArrayList<>();
        actionList.add("take");
        actionList.add("wear");

        Item hat = new Item("Hat", "A hat.", "Achievement", actionList);
        itemMap.put("hat", hat);
        inventory.addItem(hat);

        action.wearHat("hat");
        assertTrue(action.getHatIsOn());
    }

    @Test
    public void testWearHat_AlreadyWearing() {
        ArrayList<String> actionList = new ArrayList<>();
        actionList.add("wear");
        actionList.add("take");
        Item hat = new Item("Hat", "A hat.", "Achievement", actionList);

        itemMap.put("hat", hat);
        action.getCurrentLocation().addItem(hat.getName());
        inventory.addItem(hat);

        action.wearHat("hat");
        assertTrue(action.getHatIsOn());
        action.wearHat("hat");
        assertTrue(action.getHatIsOn());
    }

    @Test
    public void testWearHat_NotInInventory() {
        ArrayList<String> actionList = new ArrayList<>();
        actionList.add("wear");
        actionList.add("take");

        Item hat = new Item("Hat", "A hat.", "Achievement", actionList);
        itemMap.put("hat", hat);
        action.getCurrentLocation().addItem(hat.getName());

        action.wearHat("hat");
        assertFalse(action.getHatIsOn());
    }

    @Test
    public void testRemoveHat_Success() {
        ArrayList<String> actionList = new ArrayList<>();
        actionList.add("wear");
        actionList.add("take");
        Item hat = new Item("hat", "A hat.", "Achievement", actionList);

        itemMap.put("hat", hat);
        action.getCurrentLocation().addItem(hat.getName());
        inventory.addItem(hat);

        action.wearHat(hat.getName());
        assertTrue(action.getHatIsOn());

        action.takeOffHat(hat.getName());
        assertFalse(action.getHatIsOn());
    }

    @Test
    public void testEatItem_AddsAchievement() {
        actionList.add("eat");
        Item muffin = new Item("Muffin", "Muffin", "Muffin", actionList);
        itemMap.put("Muffin", muffin);

        inventory.addItem(muffin);
        action.eatItem(muffin.getName());
        assertTrue(action.getAchievements().contains("Muffin"));
    }

    @Test
    public void testInspectItem_DisplaysDescription() {
        action.inspectItem(testItem);
    }

    @Test
    public void testDoAction_InventoryCommand() {
        ArrayList<String> command = new ArrayList<>();
        command.add("inventory");

        action.doAction(command);
    }


    @Test
    public void testDoAction_StringCommand_Drop() {
        inventory.addItem(testItem);
        actionList.add("drop");
        Item item = new Item("gold key", "A test item.", "Achievement", actionList);
        startLocation.addItem(item.getName());

        ArrayList<String> command = new ArrayList<>();
        command.add("drop");
        command.add(item.getName());

        action.doAction(command);
        assertFalse(inventory.hasItem(testItem));
        assertTrue(startLocation.hasItem("gold key"));
    }

}
