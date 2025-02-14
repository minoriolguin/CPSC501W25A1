package core;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.*;

/*****************************************************************************
 * core.Game
 *****************************************************************************/
class Game {
    // private variables
    private boolean isRunning;
    private boolean locationChanged;
    private Location startingLocation;
    private int stepsToComplete;
    private Set<Location> locations = new HashSet<>();
    private HashMap<String, Character> characters = new HashMap<>();
    private HashMap<String, Item> items = new HashMap<>();
    private Set<String> parsedActions = new HashSet<>();
    private Control control;
    private Action action;
    private Location currentLocation;
    private Inventory inventory;
    private Scanner scanner = new Scanner(System.in);

    // files to load characters, items, actions and locations
    private final String charactersFile = "target/classes/characters.txt";
    private final String itemsFile = "target/classes/items.txt";
    private final String actionsFile = "target/classes/actions.txt";
    private final String locationsFile = "target/classes/locations.txt";

    public Game() {
        isRunning = false;
        stepsToComplete = 0;
        control = new Control();
    }

    boolean getIsRunning() { return isRunning; }
    void setIsRunning(boolean running) { isRunning = running; }

    void initializeWorld() {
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

    void displayInstructions()
    {
        System.out.println(
                """
                        ******** Welcome to Alice's Adventures in Wonderland! ********
                        
                        Instructions: This game expects input in 1-3 word combinations, you can enter \
                        north, or n for north, this also applies to, east, south and west. \
                        For northeast, you can enter northeast or ne. Capital and lowercase\
                        letters are read as the same thing. Additional commands include, inventory, \
                        take, drop, eat, wear, follow, use and talk to. To end the game at any point \
                        type 'exit', 'quit' or 'q'. Enter 'help' or 'h' at any point you find yourself \
                        stuck in the game for a list of directions. Once the game begins, you will receive a short\
                        description on where you are.
                        
                        Goal: Your goal is to explore Wonderland as Alice to reach the finish line. \
                        First enter Wonderland to meet character and find the golden key.\
                        The golden key is hidden somewhere in Wonderland and you need it to get back to above \
                        ground and win the game. You can earn achievements as you play the \
                        game by interacting with characters in Wonderland.
                        
                        Press enter to start the game.
                        """);
        scanner.nextLine();
        System.out.println("\n******** Welcome to Alice's Adventures in Wonderland! ********\n");
    }

    public void play() {
        // core.Game set-up
        initializeWorld();
        setIsRunning(true);
        displayInstructions();

        action.getCurrentLocation().displayDescription();

        // core.Game loop for state: playing
        do
        {
            stepsToComplete++;
            System.out.println("\nCurrent Step: " + stepsToComplete + "\n\n");
            String input = scanner.nextLine();

            ArrayList<String> actionWords = control.validateAndParseInput(input);
            System.out.println();
            if (actionWords.isEmpty() || actionWords == null) continue;
            if (actionWords.get(0).equals("invalid"))
            {
                System.out.println("I don't understand that command.");
                continue;
            }

            if (actionWords.get(0).equals("exit")|| actionWords.get(0).equals("quit"))
            {
                endGame(actionWords.get(0));
                continue;
            }

            if (control.isMovementCommand(actionWords.get(0)))
            {
                action.movePlayer(actionWords.get(0));
            }
            else if (actionWords.get(0).equals("enter"))
            {
                action.handleEnterDoorCommand(actionWords);
            }
            else
            {
                action.doAction(actionWords);
            }
            if (action.getWin())
            {
                String winMessage = "Congratulations on successfully completing Alice's Adventures in Wonderland!";
                System.out.println("Steps to Complete core.Game: "
                        + stepsToComplete + "\n\n"
                        + winMessage + "\n");
                endGame("quit");
            }
        } while (getIsRunning());
    }

    // Handles if the player ends the game or if the player wins the game
    public void endGame(String quit_word) {
        // if the quit word is exit or q, then double check that the user wants to exit the game rather than an area within the game
        // easy to accidentally press q when going for w and also maybe confusing to have exit when there's exits in the game
        if (getIsRunning() && quit_word.equals("exit")) {
            System.out.println(
                    "You are about to quit the game. Enter 'yes', 'q', 'y' or 'quit' to "
                            + "confirm or anything else to continue playing.\n> ");
            String input = scanner.nextLine();

            if (control.confirmQuitGame(input)) {
                setIsRunning(false);
                action.displayAchievements();
                System.out.println("The end!");
                scanner.close();
            }
            else {
                System.out.println("... resuming game play ...");
            }
        }
        else {
            setIsRunning(false);
            action.displayAchievements();
            System.out.println("The end!");
            scanner.close();
        }
    }

    public static void main(String[] args) {
        Game wonderland = new Game();
        wonderland.play();
    }
}