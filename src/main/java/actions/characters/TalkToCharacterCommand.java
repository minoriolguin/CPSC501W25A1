package actions.characters;

import actions.Command;
import core.Action;
import core.Character;

import java.util.List;

public class TalkToCharacterCommand implements Command<String> {
    @Override
    public void execute(Action action, String characterName) {
        action.talkToCharacter(characterName);
    }
}
