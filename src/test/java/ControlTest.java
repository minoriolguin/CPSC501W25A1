import core.Control;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ControlTest {
    private Control control;

    @BeforeEach
    void setUp() {
        control = new Control();
    }
    @Test
    public void splitIntoWordsTest() {
        String input = "Hello World";
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Hello", "World"));
        assertEquals(expected, control.splitIntoWords(input));
    }
}
