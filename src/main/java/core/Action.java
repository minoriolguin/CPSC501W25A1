package core;

import actions.*;
import actions.characters.FollowCharacterCommand;
import actions.characters.TalkToCharacterCommand;
import actions.display.DisplayInventoryCommand;
import actions.display.HelpCommand;
import actions.items.DropItemCommand;
import actions.items.InspectItemCommand;
import actions.items.TakeItemCommand;
import actions.items.UseItemCommand;

import java.util.*;

/*****************************************************************************
 * core.Action
 *****************************************************************************/
public class Action {

    // private variables
    private Inventory playerInventory;
    private Location currentLocation;

    // location, character, items and door maps
    private Map<String, Location> allLocations = new HashMap<>();
    private Map<String, Character> allCharacters = new HashMap<>();
    private Map<String, Item> allItems = new HashMap<>();
    private Map<String, Command> commands = new HashMap<>();
    private Map<String, String> doorMap = Map.of(
            "door 1", "door1",
            "door 2", "door2",
            "door 3", "door3",
            "door", "door");

    // validation vectors
    private List<String> validYes = Arrays.asList("yes", "y");
    // set of strings representing achievements that can be earned
    private Set<String> achievements;
    // counters and booleans
    private int counter = 0;
    private boolean win = false, lampIsOn = false, hatIsOn = false, locationChanged = false;
    private boolean door1Locked = true, door2Locked = true;
    private boolean receivedSpecialMessage = false;

    // Constructor for action
    public Action(
            Set<Location> locations,
            Location startLocation,
            Map<String, Character> characters,
            Map<String, Item> items,
            Inventory inventory) {
        this.allCharacters = characters;
        this.allItems = items;
        this.playerInventory = inventory;

        for (Location loc : locations) {
            allLocations.put(loc.getName(), loc);
        }

        if (allLocations.containsValue(startLocation)) {
            this.currentLocation = startLocation;
        } else {
            System.out.println("Error: Starting location " + startLocation.getName() + " not found.");
        }

        initializeCommandsMap();
    }

    public void initializeCommandsMap() {
        commands.put("take", new TakeItemCommand());
        commands.put("pick", new TakeItemCommand());
        commands.put("use", new UseItemCommand());
        commands.put("read", new InspectItemCommand());
        commands.put("Inspect", new InspectItemCommand());
        commands.put("drop", new DropItemCommand());
        commands.put("talk to", new TalkToCharacterCommand());
        commands.put("follow", new FollowCharacterCommand());
        commands.put("help", new HelpCommand());
        commands.put("h", new HelpCommand());
        commands.put("inventory", new DisplayInventoryCommand());
        commands.put("i", new DisplayInventoryCommand());
    }

    // single line getters
    public Location getCurrentLocation() { return this.currentLocation; }
    public boolean getLocationChanged() { return this.locationChanged; }
    public boolean getLampISOn() { return this.lampIsOn; }
    public boolean getWin() { return this.win; }
    public boolean getHatIsOn() { return this.hatIsOn; }
    public boolean getDoor1Locked() { return this.door1Locked; }
    public boolean getDoor2Locked() { return this.door2Locked; }
    public boolean getReceivedSpecialMessage() { return this.receivedSpecialMessage; }
    public int getCounter() { return this.counter; }
    public Set<String> getAchievements() { return this.achievements; }

    // set player wins
    public void playerWins() { this.win = true; }

    // setters for door locks
    public void setDoor1Lock(boolean isLocked) { this.door1Locked = isLocked; }
    public void setDoor2Lock(boolean isLocked) { this.door2Locked = isLocked; }

    // setter for location changed
    public void setLocationChanged(boolean locationChanged) { this.locationChanged = locationChanged; }

    // Other setters
    public void setCounter(int counter) { this.counter++; }
    public void setLampIsOn(boolean lampIsOn) { this.lampIsOn = lampIsOn; }
    public void setHatIsOn(boolean hatIsOn) { this.hatIsOn = hatIsOn; }
    public void setReceivedSpecialMessage(boolean receivedSpecialMessage) { this.receivedSpecialMessage = receivedSpecialMessage; }

    // method for auto transitions, when a player is transitioned without entering a command
    public void autoTransitionTo(Location nextLocation)
    {
        if (allLocations.containsValue(nextLocation)) {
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
    public void displayHelp() {
        Map<String, String> exits = currentLocation.exits;

        System.out.println("Help: try going in one of the following directions\n");
        for (String exit : exits.keySet())
        {
            System.out.println("- " + exit);
        }
    }

    // moves the player based on the command they enter
    public void movePlayer(String direction)
    {
        String nextLocationName = currentLocation.getExit(direction);

        if (!currentLocation.hasExit(direction)) {
            System.out.println("You can't go that way.");
            return;
        }

        if (checkWinCondition(nextLocationName)) {
            return;
        }

        updateLocation(nextLocationName);
    }

    private boolean checkWinCondition(String nextLocationName) {
        // special case of winning the game
        if (currentLocation.getName().equals("Return to Above Ground") && nextLocationName.equals("Riverbank"))
        {
            if (playerInventory.hasItem(allItems.get("gold key")))
            {
                playerWins();
                System.out.println("""
                            You rub your eyes, was it really that dark down there. \
                            You crawl up through the small tunnel and breathe the fresh air, \
                            feel the warm sunlight and jump for joy! You find yourself back on \
                            the riverbank. That wasn't just a dream, was it?
                            """);
                return true;
            }
        }
        return false;
    }

    private void updateLocation(String nextLocationName) {

        if (allLocations.containsKey(nextLocationName))
        {
            currentLocation = allLocations.get(nextLocationName);
            currentLocation.displayDescription();
            setLocationChanged(true);
            if (nextLocationName.equals("Rabbit Hole")) {
                autoTransitionTo(allLocations.get("Room Full of Doors"));
            }
        }
         else {
            System.out.println("The destination '" + nextLocationName + "' does not exist!");
            setLocationChanged(false);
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
    public void handleEnterDoorCommand(ArrayList<String> commandWords) {
        StringBuilder targetDoor;

        // checks if the character is in special location where they need 3 commands
        if (currentLocation.equals(allLocations.getOrDefault("Room Full of Doors", null))) {
            if (commandWords.size() < 3) {
                System.out.println("Enter what? Please specify a door.\n");
                return;
            }

            targetDoor = new StringBuilder(commandWords.get(1));
            for (int i = 2; i < commandWords.size(); ++i) {
                targetDoor.append(" ").append(commandWords.get(i));
            }
        }

        // sets the door to door_1 to make sure it's not locked
        else if (currentLocation.equals(allLocations.getOrDefault("Return to Above Ground", null))) {
            targetDoor = new StringBuilder("door1");
        }

        // otherwise set to door to handle player entering unlabeled door
        else {
            targetDoor = new StringBuilder("door");
        }

        // if the door a valid door exit
        if (doorMap.containsValue(targetDoor.toString())) {
            // if the door isn't locked
            String exit_key = doorMap.get(targetDoor.toString());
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

    // handles when the player enters 'take' item
    public void takeItem(Item item) {
        // checks if the item is in the current location
        if (currentLocation.hasItem(item.getName()) && isItem(item.getName())) {
            // tries to put item in play inventory
            boolean itemTaken = playerInventory.addItem(item);
            // if successful
            if (itemTaken) {
                // removes item from current location
                currentLocation.removeItem(item.getName());
                System.out.println("You taken " + item.getName() + ".\n");
            }
        }
        // if the player already took the item
        else if (playerInventory.hasItem(item)) {
            System.out.println("There is no more " + item.getName() + "s here.\n");
        }
        // if the item isn't in this location
        else {
            System.out.println("There is no more " + item.getName() + "s here.\n");
        }
    }

    // removes item from players inventory if player enters 'drop'
    public void dropItem(String itemName) {
        if (playerInventory.hasItem(allItems.get(itemName)) && isItem(itemName)) {
            // removes the item from player inventory if it is there and adds to current location
            playerInventory.removeItem(allItems.get(itemName), "drop");
            currentLocation.addItem(itemName);
        }
        else {
            // if the item is not in the players inventory, and they try to drop
            System.out.println("Unable to find " + itemName + " in your inventory.\n");
        }
    }

    // handles if player enters 'eat' item
    public void eatItem(String itemName) {
        addAchievement(allItems.get(itemName).getAchievement());
        playerInventory.removeItem(allItems.get(itemName), "eat");
    }

    // handles if the player tries to use a key
    public void useKey(String itemName) {
        if (playerInventory.hasItem(allItems.get(itemName))) {
            if (getCurrentLocation().getName().equals("Room Full of Doors")) {
                System.out.println("You use the gold key to unlock the door and put it back into your pocket.\n");
                setDoor1Lock(false);
            } else {
                System.out.println("You can't use the gold key here.\n");
            }
        } else {
            System.out.println("You don't have a gold key in your inventory\n");
        }
    }

    // handles if the player tries to use the flamingo
    public void useFlamingo(String itemName) {
        if (playerInventory.hasItem(allItems.get(itemName))) {
            if (getCurrentLocation().hasItem("hedgehog")) {
                addAchievement(allItems.get(itemName).getAchievement());
                System.out.println("You use the flamingo to play croquet, using the hedgehogs as croquet balls.");
            } else {
                System.out.println("You can't use the " + itemName + " with out a hedgehog ball.");
            }
        } else {
            System.out.println("You don't have a " + itemName + " in your inventory.");
        }
    }

    // handles if player enters 'wear' item
    public void wearHat(String itemName) {
        if (playerInventory.hasItem(allItems.get(itemName)) && allItems.get(itemName).isWearable()) {
            if (getHatIsOn()) {
                System.out.println("You are already wearing the hat.");
            } else {
                playerInventory.removeItem(allItems.get(itemName), "drop");
                addAchievement(allItems.get(itemName).getAchievement());
                System.out.println("You put on the hat.");
            }
        } else {
            System.out.println("You are not wearing a hat, silly.");
        }
    }

    // handles if player enters 'take off' item
    public void takeOffHat(String itemName) {
        if (hatIsOn && !playerInventory.isFull()) {
            playerInventory.addItem(allItems.get(itemName));
            System.out.println("You take off the hat and put it in your inventory.");
        } else if (getHatIsOn() && playerInventory.isFull()) {
            System.out.println("Your inventory is full, please remove an item to take off the hat and place it in your inventory.");
        } else if (!hatIsOn) {
            System.out.println("You are not wearing a hat, silly.");
        }
    }

    // toggles the light, unlocks the door 2 if light is on
    public void toggleLight() {
        lampIsOn = !lampIsOn;
        setDoor2Lock(!lampIsOn);
    }

    // checks if the string entered is a valid character
    public boolean isCharacter(String character_name) { return allCharacters.containsKey(character_name);}

    // checks if yes is a valid yes
    public boolean isYes(String input) { return validYes.contains(input); }

    // handles talk to character action
    public void talkToCharacter(String character_name) {
        if (isCharacter(character_name)) {
            Character character = allCharacters.get(character_name);
            if (getCurrentLocation().hasCharacter(character_name)) {
                receivedSpecialMessage = character.talkToPlayer(counter);
                if (counter > 2) {
                    counter = 0;
                } else {
                    counter++;
                }
                if (receivedSpecialMessage) {
                    System.out.println("The Gryphon is offering you the Golden Key, would you like to accept?");
                    Scanner scanner = new Scanner(System.in);
                    String input = scanner.nextLine();
                    if (isYes(input)) {
                        takeItem(allItems.get("gold key"));
                        addAchievement(allItems.get("gold key").getAchievement());
                        character.removeCharacterItem();
                    } else {
                        System.out.println("Never mind, move along!");
                    }
                    scanner.close();
                }
            } else {
                System.out.println("The " + character_name + " is not in the " + getCurrentLocation().getName() + ".");
            }
        } else {
            System.out.println("That character does not exist. :(");
        }
    }

    // handles follow character action
    public void followCharacter(String direction, String characterName) {
        if (isCharacter(characterName)) {
            Character character = allCharacters.get(characterName);
            if (currentLocation.hasCharacter(characterName) && character.hasAction(direction)) {
                System.out.println("You started following " + characterName + "... This seems to be a short-cut... ");
                movePlayer(direction);
            }
            else if (!currentLocation.hasCharacter(characterName)) {
                System.out.println("The " + characterName + " is not in the " + getCurrentLocation().getName() + "." );
            } else {
                System.out.println("You can't follow the " + characterName + ".");
            }
        } else {
            System.out.println("That character does not exist. :(");
        }
    }

    // add the achievement to the achievement set if it doesn't already have it
    public void addAchievement(String achievement) {
        if (achievement.isEmpty()) {
            return;
        }

        if (!achievements.contains(achievement)) {
            achievements.add(achievement);
            System.out.println("You've earned the achievement: " + achievement + ".\n");
        } else {
            System.out.println("You've already have the achievement: " + achievement + ".\n");
        }
    }

    // output the achievements that the player earned
    public void displayAchievements()
    {
        int achievementsCount = achievements.size();

        if (achievementsCount == 0)
        {
            System.out.println("\nYou did not earn any achievements.");
        }
        else if (achievementsCount == 1)
        {
            System.out.println("\n1 achievement earned:");
            System.out.println("- " + achievements.iterator().next());
        }
        else
        {
            System.out.println("\n" + achievementsCount + " achievements earned:");
            for (String achievement : achievements)
            {
                System.out.println("- " + achievement);
            }
        }
        System.out.println();
    }

    public void inspectItem(Item item) {
        System.out.println(item.getDescription());
    }

    // Takes input as vector<string> matches the action words to an above method and calls it
    public void doAction(ArrayList<String> actionWords) {
        if ((getCurrentLocation().hasItem(actionWords.get(1))) && actionWords.size() > 1) {
            Item item = allItems.get(actionWords.get(1));
            if ((actionWords.get(0).equals("read") || actionWords.get(0).equals("inspect"))) {
                addAchievement(item.getAchievement());
                System.out.println(item.getDescription());
            } else if (actionWords.get(0).equals("take") || actionWords.get(0).equals("pick")) {
                takeItem(item);
                if (!actionWords.get(1).equals("hat") && !actionWords.get(1).equals("flamingo")) {
                    addAchievement(item.getAchievement());
                }
            } else if ((actionWords.get(0).equals("turn on") || actionWords.get(0).equals("turn off")) && getCurrentLocation().hasItem("lamp")) {
                if (lampIsOn && actionWords.getFirst().equals("turn on")) {
                    System.out.println("The lamp is already on!");
                } else if (!lampIsOn && actionWords.get(0).equals("turn off")) {
                    System.out.println("The lamp is already off!");
                } else {
                    toggleLight();
                    System.out.println("The lamp " + (lampIsOn ? " is now ON." : " is now OFF."));
                }
            }
        } else if (actionWords.get(0).equals("inventory") || actionWords.get(0).equals("i")) {
            playerInventory.displayInventory();
        } else if (actionWords.get(0).equals("help") || actionWords.get(0).equals("h")) {
            displayHelp();
        } else if (actionWords.size() == 1) {
            System.out.println("You need to enter an item after " + actionWords.get(0) + " to " + actionWords.get(0) + " it.");
        } else if (actionWords.get(0).equals("use") || actionWords.get(0).equals("wear") || actionWords.get(0).equals("take off")) {
            if (actionWords.get(1).equals("flamingo")) {
                useFlamingo(actionWords.get(1));
            } else if (actionWords.get(1).equals("hat")) {
                switch (actionWords.get(0)) {
                    case "wear" -> {
                        if (!getHatIsOn()) {
                            wearHat(actionWords.get(1));
                        }
                    }
                    case "take off" -> {
                        if (getHatIsOn()) {
                            takeOffHat(actionWords.get(1));
                        }
                    }
                    case "use" -> {
                        if (getHatIsOn()) {
                            takeOffHat(actionWords.get(1));
                        } else {
                            wearHat(actionWords.get(1));
                        }
                    }
                }
            } else if (actionWords.size() > 2 && actionWords.get(1).equals("gold") && actionWords.get(2).equals("key")) {
                useKey("gold key");
            }
        } else if (actionWords.get(0).equals("eat")) {
            if (allItems.get(actionWords.get(1)).isEdible()) {
                eatItem(actionWords.get(1));
            }
            else {
                System.out.println("You can't eat " + actionWords.get(1) + "!");
            }
        } else if (actionWords.get(0).equals("talk to")) {
            talkToCharacter(actionWords.get(1));
        } else if (actionWords.get(0).equals("drop")) {
            dropItem(actionWords.get(1));
        } else if (actionWords.get(0).equals("follow")) {
            followCharacter(actionWords.get(0), actionWords.get(1));
        } else if (!getCurrentLocation().hasItem(actionWords.get(1)) && actionWords.size() == 2) {
            System.out.println("There is no " + actionWords.get(1) + " in " + getCurrentLocation().getName() + ".");
        } else {
            System.out.println("Cannot ");
            System.out.println("Cannot " + actionWords.get(0) + " in " + getCurrentLocation().getName());
        }
    }
}
