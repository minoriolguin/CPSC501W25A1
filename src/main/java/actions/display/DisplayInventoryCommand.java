package actions.display;

import actions.Command;
import core.Action;
import core.Inventory;

import java.util.List;

public class DisplayInventoryCommand implements Command<Inventory> {
    @Override
    public void execute(Action action, Inventory inventory) {
        inventory.displayInventory();
    }
}
