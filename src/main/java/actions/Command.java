package actions;

import java.util.List;
import core.Action;

public interface Command<T> {
    void execute(Action action, T param);
}
