package package2;

import java.util.List;
import java.util.Stack;

public class MacroCommand implements Command{

    private List<Command> commands;
    private Stack<Command> executedCommands;

    public MacroCommand(List<Command> commands) {
        this.commands = commands;
        executedCommands = new Stack<>();
    }

    @Override
    public void execute() {
        for (Command command : commands) {
            command.execute();
            executedCommands.push(command);
        }
    }

    @Override
    public void undo() {
        while (!executedCommands.empty()) {
            executedCommands.pop().undo();
        }
    }
}
