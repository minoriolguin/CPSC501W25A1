import core.Game;
import core.GameState;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.Scanner;

public class GameTest {

    private Game game;
    private Scanner scanner;

    @BeforeEach
    void setUp() {
        scanner = new Scanner("\n");
        game = new Game(scanner);
        game.getGameState().initializeWorld();
    }

    @AfterEach
    void tearDown() {
        game = null;
        scanner.close();
    }

    @Test
    void testGameStartsRunning() {
        game.getGameState().setIsRunning(true);
        assertTrue(game.getGameState().getIsRunning());
    }

    @Test
    void testGameEndsCorrectly() {
        game.endGame("quit");
        assertFalse(game.getGameState().getIsRunning());
    }

    @Test
    void testGameDisplaysInstructions() {
        scanner = new Scanner("\n");
        game.displayInstructions();

    }

    @Test
    void testGameLoopProcessesCommands() {
        // Simulate user input: "north" followed by "quit"
        String input = "north\nquit\n";
        scanner = new Scanner(input);
        game = new Game(scanner);
        game.play();

        assertTrue(game.getGameState().getStepsToComplete() > 0);
        assertFalse(game.getGameState().getIsRunning());
    }
}