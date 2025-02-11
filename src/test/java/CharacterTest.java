import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CharacterTest {
    Character character;
    ArrayList<String> dialogueList;
    ArrayList<String> actionList;

    @BeforeEach
    void setUp() {
        dialogueList = new ArrayList<>();
        actionList = new ArrayList<>();

        dialogueList.add("First test dialogue");
        dialogueList.add("Second test dialogue");

        actionList.add("First test action");
        actionList.add("Second test action");

        character = new Character("Test Character", "Character for testing", dialogueList, actionList);
    }

    @Test
    void testGetName() {
        assertEquals("Test Character", character.getName());
    }

    @Test
    void testGetDescription() {
        assertEquals("Character for testing", character.getDescription());
    }

    @Test
    void testGetDialogues() {
        assertEquals(dialogueList, character.getDialogues());
    }

    @Test
    void testIsGryphonFalse() {
        Assertions.assertFalse(character.isGryphon());
    }

    @Test
    void testIsGryphonTrue() {
        Character gryphonTestCharacter = new Character("Gryphon", "Character for testing", dialogueList, actionList);
        Assertions.assertTrue(gryphonTestCharacter.isGryphon());
    }
}
