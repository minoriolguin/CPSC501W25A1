package core;

import java.util.ArrayList;

/*****************************************************************************
 * core.Item
 *****************************************************************************/

public class Item {
    // private variables
    private String name, description, achievement;
    private ArrayList<String> item_actions;

    public Item() {
        this.name = "";
        this.description = "";
        this.achievement = "";
        this.item_actions = new ArrayList<>();
    }

    // Parameterized constructor
    public Item(String name, String description, String achievement, ArrayList<String> actions) {
        this.name = name;
        this.description = description;
        this.achievement = achievement;
        this.item_actions = actions;
    }

    // getters
    public String getName() { return name; }
    String getDescription() { return description; }
    String getAchievement() { return achievement; }
    ArrayList<String> getActions() { return item_actions; }

    // checkers, checks if item has certain action, if its edible or wearable
    public boolean isItemAction(String action) { return item_actions.contains(action); }
    public boolean isEdible() { return item_actions.contains("eat"); }
    public boolean isWearable() { return item_actions.contains("wear"); }
}
