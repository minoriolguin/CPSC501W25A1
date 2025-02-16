package actions.items;

import actions.Command;
import core.Action;

public class TakeOffItemCommand implements Command<String> {
    @Override
    public void execute(Action action, String itemName) {
        action.takeOffHat(itemName);
    }
}
