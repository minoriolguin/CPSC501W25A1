package actions.items;

import actions.Command;
import core.Action;
import core.Item;

import java.util.List;

public class DropItemCommand implements Command<String> {
    @Override
    public void execute(Action action, String itemName) {
        action.dropItem(itemName);
    }
}
