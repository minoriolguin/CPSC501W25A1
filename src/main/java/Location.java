import java.util.ArrayList;
import java.util.Map;

/*****************************************************************************
 * Location
 *****************************************************************************/
public class Location {

    // Private variables
    String name, description;
    String[] conditions;
    ArrayList<String> items_in_location, characters_in_location, exits, directions;

    // Constructor
    Location(String name, String description, Map<String, String> exits,
             Map<String, String> conditions) {}

    // Displays the location description
    public void displayDescription() { System.out.println(description); }
    // Getters: single liners that simply return a value
    public String getName() { return name; }
    public String[] getConditions() { return conditions; }
    public ArrayList<String> getExitList() { return exits; }
    public ArrayList<String> getCharacters() { return characters_in_location; }
    public ArrayList<String> getItems() { return items_in_location; }

    // Getters that iterate through a vector or map
    public ArrayList<String> getValidDirections() {
        directions.addAll(exits);
        return directions;
    }

//    public Item getItem(String item_name) {
//        for (String item : items_in_location) {
//            if (item == item_name) {
//                return item;
//            }
//        }
//        throw invalid_argument("Item '" + item_name + "' not found in this location.");
//    }

//    public String getExit(String direction) {
//        if (hasExit(direction)) {
//            return exits[direction];
//        } else {
//            System.out.println("Invalid direction: " + direction);
//        }
//    }

    // Functions that check if a string is valid within a map or vector and then
    // return boolean value
    public boolean hasItem(String item_name) { return items_in_location.contains(item_name); }
    public boolean hasCharacter(String character_name) { return characters_in_location.contains(character_name); }
    public boolean hasExit(String direction) { return exits.contains(direction); }

    // Adds character and item to their vectors
    public void addCharacter(String character_name) {
        characters_in_location.add(character_name);
    }
    public void addItem(String item_name) {
        items_in_location.add(item_name);
    }

    // removes character or item from their vector
    public void removeCharacter(String character_name) { characters_in_location.remove(character_name); }
    public void removeItem(String item_name) { items_in_location.remove(item_name); }
}
