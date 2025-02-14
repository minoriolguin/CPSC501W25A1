package actions.items;

import actions.Command;
import core.Action;
import core.Item;

import java.util.List;

public class UseItemCommand implements Command<String> {
    @Override
    public void execute(Action action, String itemName) {
        if (itemName.equals("flamingo")) {
            action.useFlamingo(itemName);
        }
        if (itemName.equals("hat")) {
            action.setHatIsOn(!action.getHatIsOn());
        }
    }
}
