package actions.items;

import actions.Command;
import core.Action;
import core.Item;

import java.util.List;

public class InspectItemCommand implements Command<Item> {
    @Override
    public void execute(Action action, Item item) {
        action.inspectItem(item);
    }
}
