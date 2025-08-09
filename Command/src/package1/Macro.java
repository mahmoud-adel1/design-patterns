package package1;

import java.time.LocalDateTime;
import java.util.List;

public class Macro {
    private int id;
    private List<Command> commands;
    private LocalDateTime localDateTime;

    public Macro(int id, List<Command> commands) {
        this.id = id;
        this.commands = commands;
        this.localDateTime = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public List<Command> getCommands() {
        return commands;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }
}
