package core;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.*;

public class GameState {
    private Action action;
    private Location currentLocation;
    private Inventory inventory;
    private boolean locationChanged;
    private Location startingLocation;
    private boolean isRunning;
    private int stepsToComplete;
    private Set<Location> locations = new HashSet<>();
    private HashMap<String, Character> characters = new HashMap<>();
    private HashMap<String, Item> items = new HashMap<>();
    private Set<String> parsedActions = new HashSet<>();

    // files to load characters, items, actions and locations
    private final String charactersFile = "target/classes/characters.txt";
    private final String itemsFile = "target/classes/items.txt";
    private final String actionsFile = "target/classes/actions.txt";
    private final String locationsFile = "target/classes/locations.txt";

    public GameState() {}

    public boolean getIsRunning() { return isRunning; }
    public Location getCurrentLocation() { return currentLocation; }
    public int getStepsToComplete() { return this.stepsToComplete; }
    public Action getAction() { return action; }
    public Location getStartingLocation() { return startingLocation; }
    public void setIsRunning(boolean running) { isRunning = running; }
    public void incrementSteps() { this.stepsToComplete++; }


    public void initializeWorld() {
        try {
            initializeCharacters();
            initializeItems();
            initializeActions();
            initializeLocations();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("debug starting location: " + startingLocation);

        action = new Action(locations, startingLocation, characters, items, inventory);
    }

    public void initializeCharacters() throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader(charactersFile));

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            String[] parts = line.split("\\|");
            if (parts.length < 5) continue;

            String name = parts[0];
            String description = parts[1];
            ArrayList<String> dialogueList = new ArrayList<>(Arrays.asList(parts[2].split(",")));
            ArrayList<String> actionList = new ArrayList<>(Arrays.asList(parts[3].split(",")));
            String itemName = parts[4];

            Character character = new Character(name, description, dialogueList, actionList);
            characters.put(name, character);

            if (!itemName.isEmpty() && items.containsKey(itemName)) {
                character.addItem(items.get(itemName));
            }
        }
        scanner.close();
    }

    public void initializeItems() throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader(itemsFile));

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            String[] parts = line.split("\\|");
            if (parts.length < 4) continue;

            String name = parts[0];
            String description = parts[1];
            ArrayList<String> actionList = new ArrayList<>(Arrays.asList(parts[2].split(",")));
            String achievement = parts[3];

            Item item = new Item(name, description, achievement, actionList);
            items.put(name, item);
        }
        scanner.close();
    }

    public void initializeActions() throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader(actionsFile));
        Control control = new Control();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            String[] parts = line.split("\\|");
            if (parts.length < 3) continue;

            String actionName = parts[0];
            parsedActions.add(actionName);
        }
        scanner.close();
        control.setActionCommands(parsedActions);
    }

    public void initializeLocations() throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader(locationsFile));

        do {
            String line = scanner.nextLine().trim();

            if (line.isEmpty() || line.startsWith("#")) continue;

            String[] parts = line.split("\\|");
            if (parts.length < 3) continue;

            String name = parts[0];
            String description = parts[1].replace("\\n", "\n");

            HashMap<String, String> exitMap = new HashMap<>();
            for (String exit : parts[2].split(",")) {
                String[] keyValue = exit.split("=");
                if (keyValue.length == 2) {
                    exitMap.put(keyValue[0], keyValue[1]);
                }
            }

            HashMap<String, String> conditionMap = new HashMap<>();
            if (parts.length > 3 && !parts[3].trim().isEmpty()) {
                for (String condition : parts[3].split(",")) {
                    String[] keyValue = condition.split("=");
                    if (keyValue.length == 2) {
                        conditionMap.put(keyValue[0], keyValue[1]);
                    }
                }
            }


            // process character list if field exists
            Set<String> characterList = new HashSet<>();
            if (parts.length > 4 && !parts[4].trim().isEmpty()) {
                characterList = new HashSet<>(Arrays.asList(parts[4].split(",")));
            }

            // process item list if field exists
            Set<String> itemList = new HashSet<>();
            if (parts.length > 5 && !parts[5].trim().isEmpty()) {
                itemList = new HashSet<>(Arrays.asList(parts[5].split(",")));
            }

            Location location = new Location(name, description, exitMap, conditionMap);

            if (location.getName().equals("Riverbank")) {
                this.startingLocation = location;
                this.currentLocation = location;
            }

            for (String item : itemList) {
                if (!item.isEmpty()) location.addItem(item);
            }

            for (String character : characterList) {
                if (!character.isEmpty()) location.addCharacter(character);
            }

            locations.add(location);

        } while (scanner.hasNextLine());
        scanner.close();
    }

}
