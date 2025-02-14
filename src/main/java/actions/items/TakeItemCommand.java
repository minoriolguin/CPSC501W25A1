package actions.items;

import actions.Command;
import core.Action;
import core.Item;

import java.util.List;

public class TakeItemCommand implements Command<Item> {
    @Override
    public void execute(Action action, Item item) {
        action.takeItem(item);
    }
}
