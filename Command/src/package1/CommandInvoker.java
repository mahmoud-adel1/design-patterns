package package1;

import java.net.CookieManager;
import java.util.ArrayList;
import java.util.List;

public class CommandInvoker {
    private List<Command> commands;

    public CommandInvoker() {
        commands = new ArrayList<>();
    }

    public List<Command> getCommands() {
        return commands;
    }

    public void addCommand(Command command) {
        commands.add(command);
    }

    public void executeCommands() {
        commands.forEach(command -> command.execute());
        clearCommands();
    }

    public void clearCommands() {
        commands.clear();
    }
}
