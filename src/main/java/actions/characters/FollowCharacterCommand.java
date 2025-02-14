package actions.characters;

import actions.Command;
import core.Action;
import core.Character;

import java.util.List;

public class FollowCharacterCommand implements Command<List<String>> {
    @Override
    public void execute(Action action, List<String> commands) {
        action.followCharacter(commands.get(0), commands.get(1));
    }
}
