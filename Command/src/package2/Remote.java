package package2;

public class Remote {
    private Command lastCommand;


    public void pressButton(Command command) {
        if (command != null) {
            command.execute();
            lastCommand = command;
        }
    }

    public void pressUndo() {
        if (lastCommand != null) {
            lastCommand.undo();
        }
    }
}
