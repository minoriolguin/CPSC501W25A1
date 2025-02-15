package core;

import java.util.*;

/*****************************************************************************
 * core.Game
 *****************************************************************************/
public class Game {
    // private variables

    private Control control;
    private Scanner scanner;
    private GameState gameState;

    public Game() {
        control = new Control();
        gameState = new GameState();
        scanner = new Scanner(System.in);
    }

    public Game(Scanner scanner) {
        control = new Control();
        gameState = new GameState();
        this.scanner = scanner;
    }

    public GameState getGameState() { return gameState; }
    public Control getControl() { return control; }


    public void displayInstructions()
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
        gameState.initializeWorld();
        gameState.setIsRunning(true);
        displayInstructions();

        gameState.getCurrentLocation().displayDescription();

        // core.Game loop for state: playing
        do
        {
            gameState.incrementSteps();
            System.out.println("\nCurrent Step: " + gameState.getStepsToComplete() + "\n\n");
            String input = scanner.nextLine();

            ArrayList<String> actionWords = control.validateAndParseInput(input);
            System.out.println();

            if (actionWords.isEmpty() || actionWords == null) continue;
            String currentWord = actionWords.get(0);

            if (currentWord.equals("invalid"))
            {
                System.out.println("I don't understand that command.");
                continue;
            }

            if (currentWord.equals("exit")|| currentWord.equals("quit"))
            {
                endGame(currentWord);
                continue;
            }

            if (control.isMovementCommand(currentWord))
            {
                gameState.getAction().movePlayer(currentWord);
            }
            else if (actionWords.get(0).equals("enter"))
            {
                gameState.getAction().handleEnterDoorCommand(actionWords);
            }
            else
            {
                gameState.getAction().doAction(actionWords);
            }
            if (gameState.getAction().getWin())
            {
                String winMessage = "Congratulations on successfully completing Alice's Adventures in Wonderland!";
                System.out.println("Steps to Complete core.Game: "
                        + gameState.getStepsToComplete() + "\n\n"
                        + winMessage + "\n");
                endGame("quit");
            }
        } while (gameState.getIsRunning());
    }

    // Handles if the player ends the game or if the player wins the game
    public void endGame(String quit_word) {
        // if the quit word is exit or q, then double check that the user wants to exit the game rather than an area within the game
        // easy to accidentally press q when going for w and also maybe confusing to have exit when there's exits in the game
        if (gameState.getIsRunning() && quit_word.equals("exit")) {
            System.out.println(
                    "You are about to quit the game. Enter 'yes', 'q', 'y' or 'quit' to "
                            + "confirm or anything else to continue playing.\n> ");
            String input = scanner.nextLine();

            if (control.confirmQuitGame(input)) {
               gameState.setIsRunning(false);
                gameState.getAction().displayAchievements();
                System.out.println("The end!");
                scanner.close();
            }
            else {
                System.out.println("... resuming game play ...");
            }
        }
        else {
            gameState.setIsRunning(false);
            gameState.getAction().displayAchievements();
            System.out.println("The end!");
            scanner.close();
        }
    }

    public static void main(String[] args) {
        Game wonderland = new Game();
        wonderland.play();
    }
}