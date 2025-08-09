package package1;

import java.util.ArrayList;
import java.util.List;

public class MacroStorage {

    private static List<Macro> macros = new ArrayList<>();

    private MacroStorage() {

    }

    public static void createMacro(List<Command> commands) {
        List<Command> commandList = new ArrayList<>(commands);
        Macro macro = new Macro(macros.size()+1, commandList);
        macros.add(macro);
        System.out.println("Macro " + macro.getId() + " saved");
    }

    public static List<Macro> getMacros() {
        return macros;
    }

    public static Macro getMacro(int id) {
        for (Macro macro : macros) {
            if (macro.getId() == id) {
                return macro;
            }
        }
        return null;
    }
}
