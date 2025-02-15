import core.Inventory;
import core.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {
    Inventory testInventory;
    Item testItem;
    ArrayList<String> itemActions;

    @BeforeEach
    void setUp() {
        testInventory = new Inventory();
        itemActions = new ArrayList<>();
        itemActions.add("take");
        itemActions.add("drop");
        testItem = new Item("Test core.Item", "This is an testItem2 for testing.", null, itemActions);
    }

    @Test
    void testAddItem() {
        testInventory.addItem(testItem);
        assertTrue(testInventory.hasItem(testItem));
    }

    @Test
    void testRemoveItem() {
        testInventory.addItem(testItem);
        assertTrue(testInventory.hasItem(testItem));
        String currentAction = "drop";
        testInventory.removeItem(testItem, currentAction);
        assertFalse(testInventory.hasItem(testItem));
    }
}
