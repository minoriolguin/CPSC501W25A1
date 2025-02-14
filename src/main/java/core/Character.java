package core;

import java.util.ArrayList;

/*****************************************************************************
 * core.Character
 *****************************************************************************/
public class Character {
    // Private variables
    private String name;
    private String description;
    private ArrayList<String> dialogues;
    private ArrayList<String> actions;
    private Item characterItem;

    // Parameterized constructor
    public Character(String name, String description, ArrayList<String> dialogues, ArrayList<String> actions) {
        this.name = name;
        this.description = description;
        this.dialogues = dialogues;
        this.actions = actions;
    }

    // Getters for character attributes
    public String getName() { return this.name; }
    public String getDescription() { return description; }
    public ArrayList<String> getDialogues() { return dialogues; }
    ArrayList<String> getActions() { return actions; }
    Item getCharacterItem() { return characterItem; }
    // returns boolean for special character is gryphon
    public boolean isGryphon() { return getName().equals("Gryphon"); }

    // talk to player command, returns boolean and takes counter as input
    public boolean talkToPlayer(int counter)
    {
        // checks the counter if it's a valid dialogue
        if (counter < dialogues.size())
        {
            // outputs the dialogue and checks if it should output a special message
            System.out.println(dialogues.get(counter) + ", says the " + getName() + ".");
            String specialMessage = "\"I have a gold key I betcha you'd like to take it.\"";
            if (dialogues.get(counter).equals(specialMessage)) {
                return true;
            }
        }
        else {
            // if dialogue counter is not a valid size, make it a valid size
            counter = dialogues.size() - 1;
            // output the statement
            System.out.println(dialogues.get(counter) + ", says the " + getName() + ".");
        }
        // return false if special condition wasn't met
        return false;
    }

    // add item to character
    void addItem(Item item)
    {
        characterItem = item;
    }

    // remove the item from the character
    public void removeCharacterItem()
    {
        characterItem = new Item();
    }

    // set an item as belonging to a character
    public void setCharacterItem(Item item)
    {
        characterItem = item;
    }

    // check if an action is valid for a character
    boolean hasAction(String action)
    {
        return actions.contains(action);
    }

    // checks if the character has a certain item
    boolean hasItem(String item_name)
    {
        return characterItem.getName().equals(item_name);
    }

    // Add a dialogue to a characters dialogue vector
    public void addDialogue(String dialogue)
    {
        dialogues.add(dialogue);
    }

    // Add an action to a character action vector
    public void addAction(String action)
    {
        actions.add(action);
    }

}
