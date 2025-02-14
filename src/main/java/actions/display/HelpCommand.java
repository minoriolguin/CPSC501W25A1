package actions.display;

import actions.Command;
import core.Action;
import java.util.List;

public class HelpCommand implements Command<List<String>> {
    @Override
    public void execute(Action action, List<String> helpList) {
        action.displayHelp();
    }
}
