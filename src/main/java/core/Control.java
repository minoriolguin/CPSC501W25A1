package core;

import java.util.*;

/*****************************************************************************
 * core.Control
 *****************************************************************************/
public class Control {
    // validation vectors for movements, actions, exits, confirmations, and partial commands
    Set<String> movementCommands = new HashSet<>();
    Set<String> actionCommands = new HashSet<>();
    Set<String> confirmCommands = new HashSet<>();
    Set<String> exitCommands = new HashSet<>();
    Set<String> partialCommands = new HashSet<>();
    Map<String, String> characterMap = new HashMap<>();
    Map<String, String> directionMap = new HashMap<>();
    Map<String, String> itemMap = new HashMap<>();

    String Hatter = "Hatter";
    String QueenOfHearts = "Queen Of Hearts";
    String Rabbit = "Rabbit";
    String MarchHare = "March Hare";
    String Gryphon = "Gryphon";

    // Default constructor
    public Control() {
        initializeMovementCommands();
        initializeConfirmCommands();
        initializeCharacterMap();
        initializeDirectionMap();
        initializeItemMap();
    }

    // setter for action commands vector
    public void setActionCommands(Set<String> commands) {
        this.actionCommands = commands;
    }

    // normalize direction using validation map
    public String normalizeDirection(String input) {
        if (input == null || input.trim().isEmpty()) return "";
        return directionMap.getOrDefault(input, "");
    }
    // normalize character name using validation map
    public String normalizeCharacterName(String input)
    {
        return characterMap.getOrDefault(input, null);
    }

    // normalize item name using validation map
    public String normalizeItemName(String input)
    {
        return itemMap.getOrDefault(input, null);
    }

    public void initializeMovementCommands() {
        this.movementCommands.add("north");
        this.movementCommands.add("south");
        this.movementCommands.add("east");
        this.movementCommands.add("west");
        this.movementCommands.add("northeast");
        this.movementCommands.add("southeast");
        this.movementCommands.add("northwest");
        this.movementCommands.add("southwest");
    }

    public void initializeConfirmCommands() {
        this.confirmCommands.add("yes");
        this.confirmCommands.add("y");
        this.confirmCommands.add("q");
        this.confirmCommands.add("quit");
        this.partialCommands.add("turn");
        this.partialCommands.add("talk");
    }

    public void initializeCharacterMap() {
        characterMap.put("the mad hatter", Hatter);
        characterMap.put("mad hatter", Hatter);
        characterMap.put("the hatter", Hatter);
        characterMap.put("hatter", Hatter);
        characterMap.put("the white rabbit", Rabbit);
        characterMap.put("white rabbit", Rabbit);
        characterMap.put("the rabbit", Rabbit);
        characterMap.put("rabbit", Rabbit);
        characterMap.put("march hare", MarchHare);
        characterMap.put("the march hare", MarchHare);
        characterMap.put("the hare", MarchHare);
        characterMap.put("hare", MarchHare);
        characterMap.put("gryphon", Gryphon);
        characterMap.put("the gryphon", Gryphon);
        characterMap.put("the bird", Gryphon);
        characterMap.put("bird", Gryphon);
        characterMap.put("queen of hearts", QueenOfHearts);
        characterMap.put("red queen", QueenOfHearts);
        characterMap.put("the red queen", QueenOfHearts);
        characterMap.put("queen", QueenOfHearts);
        characterMap.put("the queen", QueenOfHearts);
        characterMap.put("the queen of hearts", QueenOfHearts);
    }

    public void initializeDirectionMap() {
        directionMap.put("north", "north");
        directionMap.put("n", "north");
        directionMap.put("up", "north");
        directionMap.put("south", "south");
        directionMap.put("s", "south");
        directionMap.put("down", "south");
        directionMap.put("east", "east");
        directionMap.put("e", "east");
        directionMap.put("right", "east");
        directionMap.put("west", "west");
        directionMap.put("w", "west");
        directionMap.put("left", "west");
        directionMap.put("northeast", "northeast");
        directionMap.put("ne", "northeast");
        directionMap.put("northwest", "northwest");
        directionMap.put("nw", "northwest");
        directionMap.put("southeast", "southeast");
        directionMap.put("se", "southeast");
        directionMap.put("southwest", "southwest");
        directionMap.put("sw", "southwest");
    }

    public void initializeItemMap() {
        itemMap.put("hat", "hat");
    }

    // bools that validate whether the input is a valid command
    // uses validation vectors
    public boolean isQuitCommand(String input) { return confirmCommands.contains(input); }
    public boolean isMovementCommand(String input) { return movementCommands.contains(input); }
    public boolean isActionCommand(String input) { return actionCommands.contains(input); }
    public boolean isPartialCommand(String input) { return partialCommands.contains(input); }
    public boolean isConfirmCommand(String input) { return confirmCommands.contains(input); }

    // vaidates and parses the input, this is the method called in core.Game.cpp
    public ArrayList<String> validateAndParseInput(String input) {
        ArrayList<String> words = splitIntoWords(input);
        ArrayList<String> validatedWords = new ArrayList<>();

        if (words.isEmpty()) {
            System.out.println("Please enter a command.\n");
            return null;
        }

        if (isQuitCommand(words.get(0))) {
            if (words.get(0).equals("exit") || words.get(0).equals("q")) {
                validatedWords.add("exit");
            } else {
                validatedWords.add("quit");
            }
            return validatedWords;
        }

        // handles special cases and validates the input
        for (String word : words) {
            if (isMovementCommand(normalizeDirection(word))) {
                validatedWords.add(normalizeDirection((word)));
            } else if (isActionCommand(word) || isPartialCommand(word)) {
                if (word.equals("enter") || word.equals("door")) {
                    validatedWords.add("enter");
                    validatedWords.add("door");
                } else if (word.equals("turn")) {
                    if (words.get(1).equals("on") || words.get(2).equals("on")) {
                        validatedWords.add("turn");
                        validatedWords.add("on");
                    } else if (words.get(1).equals("off") || words.get(2).equals("off")) {
                        validatedWords.add("turn");
                        validatedWords.add("off");
                    }
                } else if (word.equals("talk")) {
                    validatedWords.add("talk to");
                    validatedWords.add(normalizeCharacterName(words.get(2)));
                } else if (word.equals("follow")) {
                    validatedWords.add("follow");
                    validatedWords.add(normalizeCharacterName(words.get(1)));
                } else if (word.equals("wear")) {
                    validatedWords.add("wear");
                    validatedWords.add(normalizeItemName(words.get(1)));
                } else if (word.equals("take") && words.get(1).equals("off")) {
                    validatedWords.add("take off");
                    validatedWords.add(normalizeItemName(words.get(2)));
                } else {
                    return words;
                }
            }
        }
        return validatedWords;
    }

    public ArrayList<String> splitIntoWords(String input) {
        ArrayList<String> words = new ArrayList<>(Arrays.asList(input.trim().split("\\s+")));
        words.replaceAll(s -> s.trim().replaceAll("[^a-zA-Z0-9]", ""));
        words.removeIf(String::isEmpty);
        return words;
    }

    boolean confirmQuitGame(String input)
    {
        ArrayList<String> words = splitIntoWords(input);
        return isConfirmCommand(words.get(0));
    }
}
