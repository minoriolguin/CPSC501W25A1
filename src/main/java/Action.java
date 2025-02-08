import java.util.*;

/*****************************************************************************
 * Action
 *****************************************************************************/
public class Action {

    // private variables
    private Inventory playerInventory;
    private Location currentLocation;

    // location, character, items and door maps
    ArrayList<Location> allLocations = new ArrayList<>();
    Map<String, Character> allCharacters;
    Map<String, Item> allItems;
    Map<String, String> doorMap = Map.of(
            "door 1", "door1",
            "door 2", "door2",
            "door 3", "door3",
            "door", "door");

    // validation vectors
    ArrayList<String> validDirections;
    List<String> validYes = Arrays.asList("yes", "y");
    // set of strings representing achievements that can be earned
    Set<String> achievements;
    // counters and bools
    int counter = 0;
    boolean win = false, lampIsOn = false, hatIsOn = false, locationChanged = false;
    boolean door1Locked = true;
    boolean door2Locked = true;
    boolean receivedSpecialMessage = false;

    // Constructor for action
    public Action(
            ArrayList<Location> locations,
            Location startLocation,
            HashMap<String, Character> characters,
            HashMap<String, Item> items,
            Inventory inventory) {
        this.allLocations = locations;
        this.allCharacters = characters;
        this.allItems = items;
        this.playerInventory = inventory;
        if (allLocations.contains(startLocation))
        {
            this.currentLocation = startLocation;
        }
        else
        {
            System.out.println("Error: Starting location " + startLocation.getName() + " not found.");
        }
    }

    // single line getters
    Location getCurrentLocation() { return this.currentLocation; }
    boolean getLocationChanged() { return this.locationChanged; }
    boolean getLampOn() { return this.lampIsOn; }
    boolean getWin() { return this.win; }

    // set player wins
    void playerWins() { this.win = true; }

    // setters for door locks
    void setDoor1Lock(boolean isLocked) { this.door1Locked = isLocked; }
    void setDoor2Lock(boolean isLocked) { this.door2Locked = isLocked; }

    // setter for location changed
    void setLocationChanged(boolean locationChanged) { this.locationChanged = locationChanged; }

    // method for auto transitions, when a player is transitioned without entering a command
    void autoTransitionTo(Location nextLocation)
    {
        if (allLocations.contains(nextLocation)) {
            currentLocation = nextLocation;
            currentLocation.displayDescription();
            setLocationChanged(true);
        }
        else {
            System.out.println("Error: The location " + nextLocation.getName() + " not found.");
            setLocationChanged(false);
        }
    }

    // displays a help menu that lists exits available to the player
    void displayHelp()
    {
        Map<String, String> exits = currentLocation.exits;

        System.out.println("Help: try going in one of the following directions\\n");
        for (String exit : exits.keySet())
        {
            System.out.println("- " + exit);
        }
    }

    // moves the player based on the command they enter
    void movePlayer(String direction)
    {
        if (currentLocation.hasExit(direction))
        {
            String nextLocationName = currentLocation.getExit(direction);

            if (nextLocationName.equals("Rabbit Hole"))
            {
                currentLocation = allLocations.get(nextLocationName);
                currentLocation.displayDescription();

                autoTransitionTo("Room Full of Doors");
                return;
            }

            // special case of winning the game
            if (currentLocation.getName().equals("Return to Above Ground") && nextLocationName.equals("Riverbank"))
            {
                if (playerInventory.hasItem("gold key"))
                {
                    playerWins();
                    System.out.println("\n\nYou rub your eyes, was it really that dark down there. "
                            + "You crawl up through the small tunnel and breathe the fresh air, "
                            + "feel the warm sunlight and jump for joy! You find yourself back on "
                            + "the riverbank. That wasn't just a dream, was it?\n");
                    return;
                }
            }

            // if the location exists
            if (allLocations.containsKey(nextLocationName)) {
                currentLocation = allLocations.get(nextLocationName);
                currentLocation.displayDescription();
                setLocationChanged(true);
            } else {
                System.out.println("The destination '" + nextLocationName + "' does not exist!");
                setLocationChanged(false);
            }
        } else {
            System.out.println("You can't go that way.");
        }
    }

    // checks if the door is locked returns bool
    public boolean isDoorLocked(String door)
    {
        if (door.equals("door1")) {
            if (door1Locked) {
                System.out.println("Door 1 is locked, maybe a key would help...");
            }
            else {
                System.out.println("You made it through the door... ");
            }
            return door1Locked;
        }
        else if (door.equals("door2")) {
            if (door2Locked) {
                System.out.println("Door 2 is locked, who knows what could shed a little light on the problem...");
            }
            else {
                System.out.println("You made it through the door... ");
            }
            return door2Locked;
        }
        else {
            System.out.println("You made it through the door... ");
            return false;
        }
    }

    // handles when the character moves through a door
    public void handleEnterDoorCommand(ArrayList<String> command_words) {
        String targetDoor;

        // checks if the character is in special location where they need 3 commands
        if (currentLocation.equals(allLocations.containsKey("Room Full of Doors"))) {
            if (command_words.size() < 3) {
                System.out.println("Enter what? Please specify a door.\n");
                return;
            }

            targetDoor = command_words[1];
            for (int i = 2; i < command_words.size(); ++i) {
                targetDoor += " " + command_words[i];
            }
        }

        // sets the door to door_1 to make sure it's not locked
        else if (currentLocation.equals(allLocations.containsKey("Return to Above Ground"))) {
            targetDoor = "door1";
        }

        // otherwise set to door to handle player entering unlabeled door
        else {
            targetDoor = "door";
        }

        // if the door a valid door exit
        if (doorMap.containsValue(targetDoor)) {
            // if the door isn't locked
            String exit_key = doorMap.at(targetDoor);
            if (!isDoorLocked(exit_key)) {
                movePlayer(exit_key);
            }
        }
        else {
            System.out.println("The door '" + targetDoor + "' does not exist.\n");
        }
    }

    // Checks if a string is an item
    public boolean isItem(String itemName) { return allItems.containsKey(itemName); }

    // finds the item by it's name, if the item is found, returns the item
    public Item findItemByName(string item_name) {
        auto it = all_items->find(item_name);
        if (it != all_items->end())
        {
            return it->second;
        }
        else
        {
            throw runtime_error("Item not found: " + item_name);
        }
    }

    // handles when the player enters 'take' item
    void takeItem(Item item)
    {
        // checks if the item is in the current location
        if (current_location->hasItem(item.getName()))
        {
            // tries to put item in play inventory
            boolean item_taken = playerInventory.addItem(item);
            // if successful
            if (item_taken)
            {
                // removes item from current location
                current_location->removeItem(item.getName());
                cout << "You have taken the " << item.getName() << ".\n";
            }
        }
        // if the player already took the item
        else if (playerInventory.hasItem(item.getName()))
        {
            cout << "There is no more " << item.getName() << "s here.\n";
        }
        // if the item isn't in this location
        else
        {
            cout << "There is no " << item.getName() << " here.\n";
        }
    }

    // removes item from players inventory if player enters 'drop'
    void dropItem(String item_name)
    {
        if (playerInventory.hasItem(item_name))
        {
            // removes the item from player inventory if it is there and adds to current location
            playerInventory.removeItem(item_name, "drop");
            current_location->addItem(item_name);
        }
        else
        {
            // if the item is not in the players inventory and they try to drop
            cout << "Unable to find " << item_name << " in your inventory." << endl;
        }
    }

    // handles if player enters 'eat' item
    void eatItem(String item_name)
    {
        addAchievement(findItemByName(item_name).getAchievement());
        playerInventory.removeItem(item_name, "eat");
    }

    // handles if the player tries to use a key
    void useKey(String item_name)
    {
        if (playerInventory.hasItem(item_name))
        {
            if (current_location->getName() == "Room Full of Doors")
            {
                cout << "You use the gold key to unlock the door and put it back into your pocket." << endl;
                setDoor1Lock(false);
            }
            else
            {
                cout << "You can't use the gold key here." << endl;
            }
        }
        else
        {
            cout << "You don't have a gold key in your inventory." << endl;
        }
    }

    // handles if the player tries to use the flamingo
    void useFlamingo(String item_name)
    {
        if (playerInventory.hasItem(item_name))
        {
            if (current_location->hasItem("hedgehog"))
            {
                addAchievement(findItemByName(item_name).getAchievement());
                cout << "You use the flamingo to play croquet, using the hedgehogs as croquet balls." << endl;
            }
            else
            {
                cout << "You can't use the " << item_name << " with out a hedgehog ball." << endl;
            }
        }
        else
        {
            cout << "You don't have a " << item_name << " in your inventory." << endl;
        }
    }

    // handles if player enters 'wear' item
    void wearHat(String item_name)
    {
        if (playerInventory.hasItem(item_name) && findItemByName(item_name).isWearable())
        {
            if (hatIsOn)
            {
                cout << "You are already wearing the hat." << endl;
            }
            else
            {
                playerInventory.removeItem(item_name, "drop");
                addAchievement(findItemByName(item_name).getAchievement());
                cout << "You put on the hat." << endl;
            }
        }
        else
        {
            cout << "You are not wearing a hat, silly." << endl;
        }
    }

    // handles if player enters 'take off' item
    void takeOffHat(String item_name)
    {
        if (hatIsOn && !playerInventory.isFull())
        {
            playerInventory.addItem(findItemByName(item_name));
            cout << "You take off the hat and put it in your inventory." << endl;
        }
        else if (hatIsOn && playerInventory.isFull())
        {
            cout << "Your inventory is full, please remove an item to take off the hat and place it in your inventory." << endl;
        }
        else if (!hatIsOn)
        {
            cout << "You are not wearing a hat, silly." << endl;
        }
    }

    // toggles the light, unlocks the door 2 if light is on
    void toggleLight()
    {
        lampIsOn = !lampIsOn;
        setDoor2Lock(!lampIsOn);
    }

    // finds the character by it's name, if the character is found, returns the character
    Character findCharacterByName(String character_name)
    {
        auto it = all_characters.find(characterName);
        if (it != all_characters->end())
        {
            return it->second;
        }
        else
        {
            throw runtime_error("Item not found: " + character_name);
        }
    }

    // checks if the string entered is a valid character
    boolean isCharacter(String character_name)
    {
        return all_characters->find(character_name) != all_characters->end();
    }

    // checks if yes is a valid yes
    boolean isYes(String input)
    {
        return find(valid_yes.begin(), valid_yes.end(), input) != valid_yes.end();
    }

    // handles talk to character action
    void talkToCharacter(String character_name)
    {
        if (isCharacter(character_name))
        {
            Character character = findCharacterByName(character_name);
            if (current_location->hasCharacter(character_name))
            {
                received_special_message = character.talkToPlayer(counter);
                if (counter > 2)
                {
                    counter = 0;
                }
                else
                {
                    counter++;
                }
                if (received_special_message)
                {
                    string input;
                    cout << "The Gryphon is offering you the Golden Key, would you like to accept?" << endl;
                    getline(cin, input);
                    if (isYes(input))
                    {
                        takeItem(findItemByName("gold key"));
                        addAchievement(findItemByName("gold key").getAchievement());
                        character.removeCharacterItem();
                    }
                    else
                    {
                        cout << "Never mind, move along!" << endl;
                    }
                }
            }
            else
            {
                cout << "The " << character_name << " is not in the " << current_location->getName() << "." << endl;
            }
        }
        else
        {
            cout << "That character does not exist. :(" << endl;
        }
    }

    // handles follow character action
    void followCharacter(String direction, String characterName)
    {
        if (isCharacter(characterName))
        {
            Character character = findCharacterByName(characterName);
            if (currentLocation.hasCharacter(characterName) && character.hasAction(direction))
            {
                System.out.println("You started following " + characterName + "... This seems to be a short-cut... ");

                movePlayer(direction);
            }
            else if (!currentLocation.hasCharacter(characterName))
            {
                System.out.println("The " + characterName + " is not in the " + currentLocation.getName() << "." );
            }
            else
            {
                cout << "You can't follow the " << character_name << "." << endl;
            }
        }
        else
        {
            cout << "That character does not exist. :(" << endl;
        }
    }

    // add the achievement to the achievement set if it doesn't already have it
    void addAchievement(String achievement)
    {
        if (achievement.isEmpty())
        {
            return;
        }

        if (achievements.find(achievement) == achievements.end())
        {
            achievements.insert(achievement);
            cout << "You've earned the achievement: " << achievement << "\n"
                    << endl;
        }
    }

    // output the achievements that the player earned
    void displayAchievements()
    {
        int achievementsCount = achievements.size();
        cout << endl;

        if (achievementsCount == 0)
        {
            cout << "You did not earn any achivements." << endl;
        }
        else if (achievementsCount == 1)
        {
            cout << "1 achievement earned:" << endl;
            cout << "- " << *achievements.begin() << endl;
        }
        else
        {
            cout << achievementsCount << " achievements earned:" << endl;
            for (const string &achievement : achievements)
            {
                cout << "- " << achievement << endl;
            }
        }

        cout << endl;
    }

    // Takes input as vector<string> matches the action words to an above method and calls it
    void doAction(ArrayList<String> action_words)
    {
        if ((current_location->hasItem(action_words[1])) && action_words.size() > 1)
        {
            Item item = findItemByName(action_words[1]);
            if ((action_words[0] == "read" || action_words[0] == "inspect"))
            {
                addAchievement(item.getAchievement());
                cout << item.getDescription() << endl;
            }
            else if (action_words[0] == "take" || action_words[0] == "pick")
            {
                takeItem(item);
                if (action_words[1] != "hat" && action_words[1] != "flamingo")
                {
                    addAchievement(item.getAchievement());
                }
            }
            else if ((action_words[0] == "turn on" || action_words[0] == "turn off") && current_location->hasItem("lamp"))
            {
                if (lampIsOn && action_words[0] == "turn on")
                {
                    cout << "The lamp is already on!" << endl;
                }
                else if (!lampIsOn && action_words[0] == "turn off")
                {
                    cout << "The lamp is already off!" << endl;
                }
                else
                {
                    toggleLight();
                    cout << "The lamp " << (lampIsOn ? " is now ON." : " is now OFF.") << endl;
                }
            }
        }
        else if (action_words[0] == "inventory" || action_words[0] == "i")
        {
            playerInventory.displayInventory();
        }
        else if (action_words[0] == "help" || action_words[0] == "h")
        {
            displayHelp();
        }
        else if (action_words.size() == 1)
        {
            cout << "You need to enter an item after " << action_words[0] << " to " << action_words[0] << " it." << endl;
        }
        else if (action_words[0] == "use" || action_words[0] == "wear" || action_words[0] == "take off")
        {
            if (action_words.size() > 1)
            {
                if (action_words[1] == "flamingo")
                {
                    useFlamingo(action_words[1]);
                }
                else if (action_words[1] == "hat")
                {
                    if (action_words[0] == "wear")
                    {
                        if (!hatIsOn)
                        {
                            wearHat(action_words[1]);
                        }
                    }
                    else if (action_words[0] == "take off")
                    {
                        if (hatIsOn)
                        {
                            takeOffHat(action_words[1]);
                        }
                    }
                    else if (action_words[0] == "use")
                    {
                        if (hatIsOn)
                        {
                            takeOffHat(action_words[1]);
                        }
                        else
                        {
                            wearHat(action_words[1]);
                        }
                    }
                }
                else if (action_words.size() > 2 && action_words[1] == "gold" && action_words[2] == "key")
                {
                    useKey("gold key");
                }
            }
        }
        else if (action_words[0] == "eat")
        {
            if (findItemByName(action_words[1]).isEdible())
            {
                eatItem(action_words[1]);
            }
            else
            {
                cout << "You can't eat " << action_words[1] << "!" << endl;
            }
        }
        else if (action_words[0] == "talk to") {
            talkToCharacter(action_words[1]);
        }
        else if (action_words[0] == "drop") {
            dropItem(action_words[1]);
        }
        else if (action_words[0] == "follow") {
            followCharacter(action_words[0], action_words[1]);
        }
        else if (!current_location.hasItem(action_words[1]) && action_words.size() == 2) {
            cout << "There is no " << action_words[1] << " in " << current_location->getName() << "." << endl;
        }
        else {
            System.out.println();
            cout << "Cannot " << action_words[0] << " in " << current_location->getName() << endl;
        }
    }
}
