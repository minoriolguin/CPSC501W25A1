package core;

import java.util.ArrayList;

/*****************************************************************************
 * core.Inventory
 *****************************************************************************/
public class Inventory {
    // private variables
    private ArrayList<Item> inventoryItems;

    // constructor
    public Inventory() {
        inventoryItems = new ArrayList<>();
    }

    // returns if the inventory is full
    public boolean isFull()
    {
        int MAX_SIZE = 5;
        return inventoryItems.size() >= MAX_SIZE;
    }

    // add item to inventory
    public boolean addItem(Item item) {
        boolean itemAdded = false;
        if (!isFull() && item.isItemAction("take")) {
            inventoryItems.add(item);
            itemAdded = true;
        }
        else if (isFull() && item.isItemAction("take")) {
            System.out.println("Your inventory is full, please drop an item to take the " + item.getName() + ".");
        }
        else {
            System.out.println("The " + item.getName() + " is not an item that you can take.");
        }
        return itemAdded;
    }

    // removes item from inventory
    public void removeItem(Item item, String currentAction) {
        if (currentAction.equals("drop")) {
            if (hasItem(item) && item.isItemAction("drop")) {
                inventoryItems.remove(item);
                System.out.println( "The " + item.getName() + " has been removed from your inventory.");
            }
        }
        else if (currentAction.equals("eat")) {
            if (hasItem(item) && item.isItemAction("eat")) {
                inventoryItems.remove(item);
                System.out.println("You ate the " + item.getName() + ".");
            }
        }
        else {
            System.out.println("The " + item.getName() + " is not in your inventory and cannot be removed.");
        }
    }

    // checks if inventory has item
    public boolean hasItem(Item item) {
        return inventoryItems.contains(item);
    }

    // shows inventory contents
    public void displayInventory() {
        if (inventoryItems.isEmpty()) {
            System.out.println("Your inventory is empty.");
        }
        else {
            System.out.println("core.Inventory:");
            for (Item item : inventoryItems) {
                System.out.println(" - " + item.getName());
            }
        }
    }

}
