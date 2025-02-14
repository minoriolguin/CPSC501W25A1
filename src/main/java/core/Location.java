package core;

import java.util.ArrayList;
import java.util.Map;

/*****************************************************************************
 * core.Location
 *****************************************************************************/
public class Location {

    // Private variables
    String name, description;
    Map<String, String> conditions, exits;
    ArrayList<String> itemsInLocation, charactersInLocation;

    // Constructor
    public Location(String name, String description, Map<String, String> exits,
                    Map<String, String> conditions) {
        this.name = name;
        this.description = description;
        this.exits = exits;
        this.conditions = conditions;
        this.itemsInLocation = new ArrayList<>();
        this.charactersInLocation = new ArrayList<>();
    }

    // Displays the location description
    public void displayDescription() { System.out.println(description); }

    // Getters: single liners that simply return a value
    public String getName() { return name; }
    public Map<String, String> getConditions() { return conditions; }
    public Map<String, String> getExitList() { return exits; }
    public ArrayList<String> getCharacters() { return charactersInLocation; }
    public ArrayList<String> getItems() { return itemsInLocation; }

    // Getters that iterate through a vector or map
    public ArrayList<String> getValidDirections() {
        return new ArrayList<>(exits.keySet());
    }

    public String getItem(String itemName) {
        if (itemsInLocation.contains(itemName)) {
            return itemName;
        } else {
            throw new IllegalArgumentException("core.Item " + itemName + " not found in this location.");
        }
    }

    public String getExit(String direction) {
        if (exits.containsKey(direction)) {
            return exits.get(direction);
        } else {
            throw new IllegalArgumentException("Invalid direction: " + direction);
        }
    }

    // Checks if the location has the specified object
    public boolean hasItem(String itemName) { return itemsInLocation.contains(itemName); }
    public boolean hasCharacter(String characterName) { return charactersInLocation.contains(characterName); }
    public boolean hasExit(String direction) { return exits.containsKey(direction); }

    // Adds character and item to their vectors
    public void addCharacter(String character_name) { charactersInLocation.add(character_name); }
    public void addItem(String item_name) { itemsInLocation.add(item_name); }

    // removes character or item from their vector
    public void removeCharacter(String character_name) { charactersInLocation.remove(character_name); }
    public void removeItem(String item_name) { itemsInLocation.remove(item_name); }
}
